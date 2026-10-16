// Package masque — gomobile-обвязка над usque (реимплементация MASQUE-режима
// Cloudflare WARP, CONNECT-IP / RFC 9484) для Android-приложения LARP.
//
// Экспортируются только типы-примитивы (string/int/bool/error) — требование
// gomobile bind. Kotlin-сторона:
//  1. Register — разовая регистрация устройства в WARP + enroll MASQUE-ключа,
//     возвращает JSON конфига (формат config.json из usque);
//  2. StartTunnel — принимает fd от VpnService (ParcelFileDescriptor.detachFd()),
//     поднимает CONNECT-IP туннель и качает пакеты в обе стороны;
//  3. StopTunnel — гасит.
package masque

import (
	"context"
	"crypto/ecdsa"
	"crypto/elliptic"
	"crypto/rand"
	"crypto/x509"
	"encoding/base64"
	"encoding/json"
	"errors"
	"fmt"
	"math/big"
	"os"
	"sync"
	"time"

	"github.com/Diniboy1123/usque/api"
	"github.com/Diniboy1123/usque/config"
	"github.com/Diniboy1123/usque/models"
)

const (
	// SNI по умолчанию — как у официального клиента. Cloudflare принимает
	// соединение с любым SNI, поэтому Kotlin-сторона может подменять домен
	// для обхода DPI-фильтров.
	DefaultSNI = "consumer-masque.cloudflareclient.com"

	connectPort     = 443
	keepalivePeriod = 15 * time.Second
	reconnectDelay  = 3 * time.Second
)

var (
	mu     sync.Mutex
	cancel context.CancelFunc
	device api.TunnelDevice
)

// fdTunDevice — TUN-адаптер поверх дескриптора VpnService: это обычный
// поток, один read/write — один IP-пакет. Тот же принцип, что у
// wireguard-go NativeTun, но без netlink (на Android его нет).
type fdTunDevice struct {
	file *os.File
}

func (t *fdTunDevice) ReadPacket(buf []byte) (int, error)  { return t.file.Read(buf) }
func (t *fdTunDevice) WritePacket(pkt []byte) error        { _, err := t.file.Write(pkt); return err }
func (t *fdTunDevice) Close() error                        { return t.file.Close() }

// Register регистрирует новое устройство в WARP и зачисляет MASQUE-ключ.
// deviceModel — человекочитаемая модель (Build.MODEL), deviceName — имя девайса
// в аккаунте Cloudflare. Возвращает JSON конфига (формат config.json usque).
func Register(deviceModel string, deviceName string) (string, error) {
	mu.Lock()
	defer mu.Unlock()
	if cancel != nil {
		return "", errors.New("туннель уже запущен, регистрация недоступна")
	}

	accountData, err := api.Register(deviceModel, "en_US", "", true)
	if err != nil {
		return "", fmt.Errorf("регистрация в WARP не удалась: %w", err)
	}

	_, pubDER, privKey, err := generateEcKeyPair()
	if err != nil {
		return "", fmt.Errorf("генерация ключа не удалась: %w", err)
	}

	updated, err := api.EnrollKey(accountData.ID, accountData.Token, pubDER, deviceName)
	if err != nil {
		return "", fmt.Errorf("enroll ключа не удался: %w", err)
	}

	cfg := buildConfig(privKey, updated, accountData.Token)
	out, err := json.Marshal(cfg)
	if err != nil {
		return "", fmt.Errorf("сериализация конфига не удалась: %w", err)
	}
	return string(out), nil
}

// Enroll перевыпускает MASQUE-ключ для существующего аккаунта из конфига
// (нужно, например, после переключения аккаунта на WireGuard-режим).
func Enroll(configJSON string, deviceName string) (string, error) {
	mu.Lock()
	defer mu.Unlock()
	if cancel != nil {
		return "", errors.New("туннель уже запущен, enroll недоступен")
	}

	cfg, err := parseConfig(configJSON)
	if err != nil {
		return "", err
	}
	config.AppConfig = *cfg

	priv, err := cfg.GetEcPrivateKey()
	if err != nil {
		return "", fmt.Errorf("битый приватный ключ: %w", err)
	}
	pub, err := x509.MarshalPKIXPublicKey(&priv.PublicKey)
	if err != nil {
		return "", fmt.Errorf("сериализация публичного ключа не удалась: %w", err)
	}

	updated, err := api.EnrollKey(cfg.ID, cfg.AccessToken, pub, deviceName)
	if err != nil {
		return "", fmt.Errorf("enroll ключа не удался: %w", err)
	}

	fresh := buildConfig(priv, updated, cfg.AccessToken)
	out, err := json.Marshal(fresh)
	if err != nil {
		return "", fmt.Errorf("сериализация конфига не удалась: %w", err)
	}
	return string(out), nil
}

// StartTunnel поднимает MASQUE-туннель. tunFD — файловый дескриптор TUN-интерфейса
// от VpnService (ParcelFileDescriptor.detachFd()), mtu — MTU интерфейса (1280),
// sni — SNI для TLS (пусто — дефолтный домен Cloudflare), useHTTP2 — TCP-fallback
// для сетей, где режут QUIC. Функция асинхронная: вернулась без ошибки —
// супервизор реконнектов запущен.
func StartTunnel(configJSON string, tunFD int, mtu int, sni string, useHTTP2 bool) error {
	mu.Lock()
	defer mu.Unlock()
	if cancel != nil {
		return errors.New("туннель уже запущен")
	}

	cfg, err := parseConfig(configJSON)
	if err != nil {
		return err
	}
	// config.SelectEndpointFromConfig читает глобальный AppConfig
	config.AppConfig = *cfg

	privKey, err := cfg.GetEcPrivateKey()
	if err != nil {
		return fmt.Errorf("битый приватный ключ: %w", err)
	}
	peerPubKey, err := cfg.GetEcEndpointPublicKey()
	if err != nil {
		return fmt.Errorf("битый публичный ключ эндпоинта: %w", err)
	}

	cert, err := generateCert(privKey)
	if err != nil {
		return fmt.Errorf("генерация сертификата не удалась: %w", err)
	}
	if sni == "" {
		sni = DefaultSNI
	}
	tlsConfig, err := api.PrepareTlsConfig(privKey, peerPubKey, cert, sni, false)
	if err != nil {
		return fmt.Errorf("подготовка TLS не удалась: %w", err)
	}

	endpoint, err := config.SelectEndpointFromConfig(useHTTP2, false, connectPort)
	if err != nil {
		return fmt.Errorf("выбор эндпоинта не удался: %w", err)
	}

	// TUN из дескриптора VpnService: detachFd() в Kotlin, чтобы fd не закрылся GC
	file := os.NewFile(uintptr(tunFD), "larp-tun")
	if file == nil {
		return fmt.Errorf("не удалось открыть fd %d", tunFD)
	}
	dev := &fdTunDevice{file: file}

	ctx, doCancel := context.WithCancel(context.Background())
	cancel = doCancel
	device = dev

	go api.MaintainTunnel(ctx, api.MaintainTunnelConfig{
		TLSConfig:         tlsConfig,
		KeepalivePeriod:   keepalivePeriod,
		InitialPacketSize: 0, // 0 — auto с PMTU discovery
		Endpoint:          endpoint,
		Device:            api.NewNetstackAdapter(dev),
		MTU:               mtu,
		ReconnectDelay:    reconnectDelay,
		AlwaysReconnect:   true,
		UseHTTP2:          useHTTP2,
	})
	return nil
}

// StopTunnel гасит туннель. Повторные вызовы безопасны.
func StopTunnel() {
	mu.Lock()
	defer mu.Unlock()
	stopLocked()
}

// IsRunning сообщает, запущен ли туннель.
func IsRunning() bool {
	mu.Lock()
	defer mu.Unlock()
	return cancel != nil
}

func stopLocked() {
	if cancel != nil {
		cancel()
		cancel = nil
	}
	if device != nil {
		_ = device.Close()
		device = nil
	}
}

func parseConfig(configJSON string) (*config.Config, error) {
	var cfg config.Config
	if err := json.Unmarshal([]byte(configJSON), &cfg); err != nil {
		return nil, fmt.Errorf("битый JSON конфига: %w", err)
	}
	if cfg.PrivateKey == "" || cfg.EndpointV4 == "" || cfg.ID == "" || cfg.AccessToken == "" {
		return nil, errors.New("в конфиге нет ключей id/access_token/endpoint — нужна регистрация")
	}
	return &cfg, nil
}

// buildConfig повторяет маппинг из cmd/register.go usque: в эндпоинтах
// приходит мусор вида "162.159.198.1:0" и "[2606:...]:0" — отрезаем порты.
func buildConfig(privKey *ecdsa.PrivateKey, account *models.AccountData, token string) config.Config {
	peer := account.Config.Peers[0]

	endpointV4 := peer.Endpoint.V4
	if len(endpointV4) > 2 {
		endpointV4 = endpointV4[:len(endpointV4)-2]
	}
	endpointV6 := peer.Endpoint.V6
	if len(endpointV6) > 4 {
		endpointV6 = endpointV6[1 : len(endpointV6)-3]
	}

	privDER, err := x509.MarshalECPrivateKey(privKey)
	if err != nil {
		privDER = nil
	}

	return config.Config{
		PrivateKey:     base64.StdEncoding.EncodeToString(privDER),
		EndpointV4:     endpointV4,
		EndpointV6:     endpointV6,
		EndpointH2V4:   config.DefaultEndpointH2V4,
		EndpointH2V6:   config.DefaultEndpointH2V6,
		EndpointPubKey: peer.PublicKey,
		ID:             account.ID,
		AccessToken:    token,
		IPv4:           account.Config.Interface.Addresses.V4,
		IPv6:           account.Config.Interface.Addresses.V6,
	}
}

func generateEcKeyPair() (privDER []byte, pubDER []byte, privKey *ecdsa.PrivateKey, err error) {
	privKey, err = ecdsa.GenerateKey(elliptic.P256(), rand.Reader)
	if err != nil {
		return nil, nil, nil, err
	}
	privDER, err = x509.MarshalECPrivateKey(privKey)
	if err != nil {
		return nil, nil, nil, err
	}
	pubDER, err = x509.MarshalPKIXPublicKey(&privKey.PublicKey)
	if err != nil {
		return nil, nil, nil, err
	}
	return privDER, pubDER, privKey, nil
}

func generateCert(privKey *ecdsa.PrivateKey) ([][]byte, error) {
	cert, err := x509.CreateCertificate(rand.Reader, &x509.Certificate{
		SerialNumber: big.NewInt(0),
		NotBefore:    time.Now(),
		NotAfter:     time.Now().Add(24 * time.Hour),
	}, &x509.Certificate{}, &privKey.PublicKey, privKey)
	if err != nil {
		return nil, err
	}
	return [][]byte{cert}, nil
}
