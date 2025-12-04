package xyz.milosworks.donotthesnack.config

var config: Config = Config()

data class Config(
    val ignoredPokemon: List<String> = emptyList()
)