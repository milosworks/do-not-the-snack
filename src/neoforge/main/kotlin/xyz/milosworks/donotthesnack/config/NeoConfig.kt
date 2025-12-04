package xyz.milosworks.donotthesnack.config

import net.neoforged.neoforge.common.ModConfigSpec

class NeoConfig(builder: ModConfigSpec.Builder) {
    val ignoredPokemon: ModConfigSpec.ConfigValue<List<String>> =
        builder.comment("The list of pokemon to not be spawned by poke snacks")
            .defineListAllowEmpty("ignored_pokemon", mutableListOf<String>(), { "" }) { it is String }

    companion object {
        val CONFIG: NeoConfig
        val CONFIG_SPEC: ModConfigSpec

        init {
            val pair = ModConfigSpec.Builder()
                .configure(::NeoConfig)
            CONFIG = pair.left
            CONFIG_SPEC = pair.right
        }

        fun bakeConfig() {
            config = Config(
                ignoredPokemon = CONFIG.ignoredPokemon.get()
            )
        }
    }
}