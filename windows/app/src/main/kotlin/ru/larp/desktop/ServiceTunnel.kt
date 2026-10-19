package ru.larp.desktop

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.Base64
import java.util.concurrent.atomic.AtomicBoolean

sealed interface TunnelStatus {
    data object Down : TunnelStatus
    data object Connecting : TunnelStatus
    data object Up : TunnelStatus
    data class Failed(val error: String) : TunnelStatus
}

data class TunnelStats(
    val rxBytes: Long = 0L,
    val txBytes: Long = 0L,
    val lastHandshakeSec: Long = -1L,
    val endpoint: String = "—",
)

/**
 * Туннель на Windows = служба LARP. Служебный процесс (larp-helper.exe)
 * грузит официальный tunnel.dll из AmneziaWG for Windows — весь системный
 * код (wintun, адреса, маршруты, DNS, junk AWG, реконнекты) готовый.
 *
 * Приложение: пишет конфиг в %ProgramData%\LARP, копирует бинарники и
 * управляет службой через элевацию (на машинах с включённым UAC — один
 * запрос на действие).
 */
class ServiceTunnel(private val scope: CoroutineScope) {

    private val busy = AtomicBoolean(false)

    private val _status = MutableStateFlow<TunnelStatus>(TunnelStatus.Down)
    val status: StateFlow<TunnelStatus> = _status.asStateFlow()

    private val _stats = MutableStateFlow(TunnelStats())
    val stats: StateFlow<TunnelStats> = _stats.asStateFlow()

    private var pollJob: Job? = null

    init {
        startPoll()
    }

    fun connect(confText: String) {
        if (!busy.compareAndSet(false, true)) return
        _status.value = TunnelStatus.Connecting
        scope.launch(Dispatchers.IO) {
            try {
                val confPath = serviceConfPath()
                Files.createDirectories(confPath.parent)
                Files.write(confPath, confText.toByteArray(Charsets.UTF_8))

                val assets = resolveAssets()
                    ?: error("Не найдены файлы туннеля (larp-helper.exe, tunnel.dll, wintun.dll) — переустанови приложение.")

                val helperLog = Paths.get(System.getenv("ProgramData") ?: "C:\\ProgramData", "LARP", "larp-helper.log")
                runCatching { Files.deleteIfExists(helperLog) }

                fun q(s: Any): String = s.toString().replace("'", "''")
                val inner = buildString {
                    append("sc.exe stop LARP >NUL 2>&1; sc.exe delete LARP >NUL 2>&1; ")
                    append("New-Item -ItemType Directory -Force -Path '").append(q(binDir)).append("' | Out-Null; ")
                    for (f in listOf("larp-helper.exe", "tunnel.dll", "wintun.dll")) {
                        append("Copy-Item '").append(q(assets.resolve(f))).append("' '")
                            .append(q(binDir)).append("\\").append(f).append("' -Force; ")
                    }
                    append("New-Service -Name LARP -BinaryPathName '")
                        .append('"').append(q(binDir.resolve("larp-helper.exe")))
                        .append("\" -confFile \"").append(q(confPath))
                        .append("\" -name LARP -stats \"").append(q(statsPath)).append("\" -log \"").append(q(helperLog)).append("\"' ")
                    append("-DisplayName 'LARP Tunnel' -StartupType Manual | Out-Null; ")
                    append("Start-Service LARP")
                }

                val output = runElevated(inner)
                if (output.exit != 0) {
                    error("Не удалось установить службу (exit=${output.exit}). ${output.text.take(300)}")
                }

                var running = false
                val deadline = System.currentTimeMillis() + 30_000
                while (System.currentTimeMillis() < deadline) {
                    if (queryServiceRunning()) {
                        running = true
                        break
                    }
                    delay(500)
                }
                if (!running) {
                    val helperTail = runCatching {
                        Files.readAllLines(helperLog).takeLast(8).joinToString("\n")
                    }.getOrNull()?.takeIf { it.isNotBlank() }
                    error(
                        "Служба LARP не перешла в Running за 30с."
                            + (helperTail?.let { " Лог: $it" } ?: ""),
                    )
                }
                busy.set(false)
                _status.value = TunnelStatus.Up
            } catch (t: Throwable) {
                busy.set(false)
                if (_status.value is TunnelStatus.Connecting) {
                    _status.value = TunnelStatus.Failed(t.message ?: "Не удалось запустить туннель")
                }
            }
        }
    }

    fun disconnect() {
        if (!busy.compareAndSet(false, true)) return
        scope.launch(Dispatchers.IO) {
            runCatching { runElevated("Stop-Service LARP -Force -ErrorAction SilentlyContinue") }
            busy.set(false)
            _status.value = TunnelStatus.Down
            _stats.value = TunnelStats()
        }
    }

    private fun startPoll() {
        pollJob = scope.launch(Dispatchers.IO) {
            while (isActive) {
                if (!busy.get()) refreshOnce()
                delay(3_000)
            }
        }
    }

    private fun queryServiceRunning(): Boolean =
        powershellOut("(Get-Service LARP -ErrorAction SilentlyContinue).Status")
            .trim().equals("Running", ignoreCase = true)

    private fun refreshOnce() {
        val running = queryServiceRunning()
        val stats = readStats()
        if (!busy.get()) {
            _status.value = if (running) TunnelStatus.Up else TunnelStatus.Down
        }
        _stats.value = stats
    }

    /** stats.txt: rx\ntx\nhandshake\nendpoint (пишет хелпер из UAPI-пайпа). */
    private fun readStats(): TunnelStats = runCatching {
        val lines = Files.readAllLines(statsPath)
        TunnelStats(
            rxBytes = lines.getOrNull(0)?.toLongOrNull() ?: 0L,
            txBytes = lines.getOrNull(1)?.toLongOrNull() ?: 0L,
            lastHandshakeSec = lines.getOrNull(2)?.toLongOrNull() ?: -1L,
            endpoint = lines.getOrNull(3)?.takeIf { it.isNotBlank() } ?: "—",
        )
    }.getOrDefault(TunnelStats())

    private fun serviceConfPath(): Path =
        Paths.get(System.getenv("ProgramData") ?: "C:\\ProgramData", "LARP", "larp.conf")

    private val binDir: Path =
        Paths.get(System.getenv("ProgramData") ?: "C:\\ProgramData", "LARP", "bin")

    private val statsPath: Path =
        Paths.get(System.getenv("ProgramData") ?: "C:\\ProgramData", "LARP", "stats.txt")

    /** Папка с бинарниками туннеля: рядом с exe приложения или его родителем. */
    private fun resolveAssets(): Path? {
        val candidates = buildList {
            System.getenv("LARP_TUNNEL")?.let { add(Paths.get(it)) }
            System.getProperty("jpackage.app-dir")?.let { dir ->
                val d = Paths.get(dir)
                add(d.resolve("tunnel"))
                d.parent?.let { add(it.resolve("tunnel")) }
            }
            ProcessHandle.current().info().command().ifPresent { cmd ->
                val dir = Paths.get(cmd).toAbsolutePath().parent
                add(dir.resolve("tunnel"))
                dir.parent?.let { add(it.resolve("tunnel")) }
            }
            add(Paths.get("tunnel").toAbsolutePath())
            add(Paths.get("..").toAbsolutePath().resolve("tunnel"))
            add(Paths.get("..", "..").toAbsolutePath().resolve("tunnel"))
        }
        val found = candidates.firstOrNull { dir ->
            Files.isRegularFile(dir.resolve("larp-helper.exe")) &&
                Files.isRegularFile(dir.resolve("tunnel.dll")) &&
                Files.isRegularFile(dir.resolve("wintun.dll"))
        }
        if (found == null) {
            println("LARP: файлы туннеля не найдены, проверял: ${candidates.joinToString(", ")}")
        }
        return found
    }

    /** Запуск команды с повышением прав; вывод — stdout+stderr процесса. */
    private fun runElevated(command: String): Output {
        val encoded = Base64.getEncoder().encodeToString(command.toByteArray(Charsets.UTF_16LE))
        val ps = "Start-Process powershell -Verb RunAs -WindowStyle Hidden -ArgumentList " +
            "'-NoProfile','-EncodedCommand','$encoded'"
        val shell = ProcessBuilder(
            "powershell", "-NoProfile", "-Command",
            "[Console]::OutputEncoding=[Text.Encoding]::UTF8; " + ps,
        ).redirectErrorStream(true).start()
        val text = shell.inputStream.bufferedReader().readText()
        val exit = shell.waitFor()
        return Output(exit, text)
    }

    private fun powershellOut(script: String): String = runCatching {
        val shell = ProcessBuilder(
            "powershell", "-NoProfile", "-Command",
            "[Console]::OutputEncoding=[Text.Encoding]::UTF8; " + script,
        ).redirectErrorStream(true).start()
        val text = shell.inputStream.bufferedReader().readText()
        shell.waitFor()
        text
    }.getOrDefault("")

    private class Output(val exit: Int, val text: String)
}
