# LARP для Windows

Нативный десктопный клиент: тот же WARP-over-AWG, что и в Android-версии.

## Архитектура

- `engine/` — Go-движок `larp-engine.exe` (обёртка над `amneziawg-go` + wintun).
  Читает AWG-конфиг, поднимает адаптер `LARP`, настраивает адреса/маршруты/DNS
  и обслуживает локальный TCP-API `127.0.0.1:58700` на UAPI-протоколе
  (`get=1` — статистика, `quit=1` — остановка).
- `app/` — Kotlin + Compose Desktop UI: регистрация WARP, тумблер, статистика,
  пресеты DNS-резолверов. Движок запускается с повышением прав (UAC-запрос
  при включении VPN — создание wintun-адаптера требует админа).

## Сборка движка

Нужен Go 1.21+. Затем:

```sh
cd windows/engine
go mod tidy
go build -o larp-engine.exe .
```

Рядом с `larp-engine.exe` положи `wintun.dll` (amd64, из архива wintun.net,
версия 0.14.x) — драйвер загружается из папки приложения.

## Сборка приложения

```sh
cd windows
gradlew.bat :app:createDistributable
```

Результат: `app/build/compose/binaries/main/app/LARP/` (папка с `LARP.exe`
и собственным JRE). Скопируй движок в пакет:

```sh
mkdir app/build/compose/binaries/main/app/LARP/engine
copy windows\engine\larp-engine.exe app\build\compose\binaries\main\app\LARP\engine\
copy windows\engine\wintun.dll      app\build\compose\binaries\main\app\LARP\engine\
```

Либо просто положи `larp-engine.exe` + `wintun.dll` в `%APPDATA%\LARP\engine\` —
клиент ищет движок там.

## Запуск

1. Запусти `LARP.exe`.
2. «Создать WARP-профиль» — регистрация в Cloudflare (уходит только публичный ключ).
3. Выбери DNS-резолвер (Comss.one / GeoHide / AstraCat / нейтральный).
4. Тумблер → UAC-запрос → «Подключено». RX/TX и время handshake — живые, из ядра.

Выключение тумблером. Если движок завис — сработает принудительный
`Stop-Process` (повторный UAC-запрос).

## Безопасность / заметки

- TCP-API слушает только `127.0.0.1` — доступ с других машин невозможен.
- Движок умирает вместе с процессом: туннель не остаётся висеть после
  закрытия приложения (в отличие от Android-версии).
- Endpoint-скан, автофоллбэк и MASQUE — в планах; сейчас дефолтный
  `engage.cloudflareclient.com:4500`.
