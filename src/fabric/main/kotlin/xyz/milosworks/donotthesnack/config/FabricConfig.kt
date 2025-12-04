package xyz.milosworks.donotthesnack.config

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import net.fabricmc.loader.api.FabricLoader
import xyz.milosworks.donotthesnack.DoNotTheSnack
import java.nio.file.Files
import java.nio.file.Path

object FabricConfig {
    val gson: Gson = GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create()
    val configFile: Path = FabricLoader.getInstance().configDir.resolve("${DoNotTheSnack.ID}.json")

    fun loadConfig() {
        if (Files.exists(configFile)) {
            try {
                val reader = configFile.toFile().reader()
                val loadedConfig = gson.fromJson(reader, Config::class.java)

                config = loadedConfig
            } catch (e: Error) {
                DoNotTheSnack.LOGGER.error("Could not read config file", e)
            }
        } else createConfig()
    }

    fun createConfig() {
        try {
            val json = gson.toJson(config)
            configFile.toFile().writeText(json)
        } catch (e: Error) {
            DoNotTheSnack.LOGGER.error("Could not write config file", e)
        }
    }
}