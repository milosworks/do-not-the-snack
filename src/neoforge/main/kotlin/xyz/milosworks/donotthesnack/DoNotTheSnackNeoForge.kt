package xyz.milosworks.donotthesnack

import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod
import net.neoforged.fml.config.ModConfig
import net.neoforged.fml.event.config.ModConfigEvent
import xyz.milosworks.donotthesnack.config.NeoConfig

@Mod(DoNotTheSnack.ID)
class PhasorsNeoForge(modBus: IEventBus, container: ModContainer) {
    init {
        container.registerConfig(ModConfig.Type.SERVER, NeoConfig.CONFIG_SPEC)

        modBus.addListener<ModConfigEvent.Loading> { NeoConfig.bakeConfig() }

        modBus.addListener<ModConfigEvent.Reloading> { NeoConfig.bakeConfig() }
    }
}