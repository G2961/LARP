package ru.larp.desktop

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.Properties

/** Пути и сохранённое состояние настольного клиента (%APPDATA%/LARP). */
object Store {

    val appDir: Path = Paths.get(System.getenv("APPDATA") ?: ".", "LARP")

    val confPath: Path = appDir.resolve("warp.conf")
    private val propsPath: Path = appDir.resolve("state.properties")

    fun ensureDirs() {
        Files.createDirectories(appDir)
    }

    fun loadConf(): String? =
        confPath.toFile().takeIf { it.isFile }?.readText()

    fun saveConf(text: String) {
        ensureDirs()
        confPath.toFile().writeText(text)
    }

    fun loadProp(key: String): String? {
        val f = propsPath.toFile()
        if (!f.isFile) return null
        val props = Properties()
        f.inputStream().use { props.load(it) }
        return props.getProperty(key)
    }

    fun saveProp(key: String, value: String?) {
        ensureDirs()
        val props = Properties()
        val f = propsPath.toFile()
        if (f.isFile) f.inputStream().use { props.load(it) }
        if (value == null) props.remove(key) else props.setProperty(key, value)
        f.outputStream().use { props.store(it, "LARP desktop state") }
    }
}
