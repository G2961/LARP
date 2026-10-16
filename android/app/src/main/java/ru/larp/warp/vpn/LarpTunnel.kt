package ru.larp.warp.vpn

import org.amnezia.awg.backend.Tunnel

/**
 * Минимальная реализация интерфейса [Tunnel] из AmneziaWG.
 * Имя — из настроек (≤15 символов, латиница/цифры), колбэк onStateChange
 * прокидывает изменение состояния наверх в [VpnEngine].
 */
class LarpTunnel(
    private val name: String,
    private val onState: (Tunnel.State) -> Unit,
) : Tunnel {

    override fun getName(): String = name

    override fun onStateChange(newState: Tunnel.State) {
        onState(newState)
    }
}
