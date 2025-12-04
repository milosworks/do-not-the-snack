package xyz.milosworks.donotthesnack.helpers

import com.cobblemon.mod.common.api.spawning.detail.PokemonSpawnDetail
import com.cobblemon.mod.common.api.spawning.detail.SpawnDetail
import xyz.milosworks.donotthesnack.config.config

object PokeSnackMixinHelper {
    fun shouldDeny(detail: SpawnDetail): Boolean {
        return !(detail is PokemonSpawnDetail && config.ignoredPokemon.contains(detail.pokemon.species))
    }
}