package xyz.milosworks.donotthesnack

import net.fabricmc.api.ModInitializer
import xyz.milosworks.donotthesnack.config.FabricConfig

object DoNotTheSnackFabric : ModInitializer {
    override fun onInitialize() {
        FabricConfig.loadConfig()
    }
}