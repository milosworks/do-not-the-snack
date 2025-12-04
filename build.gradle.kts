import earth.terrarium.cloche.api.metadata.CommonMetadata

plugins {
    idea

    alias(libs.plugins.kotlin.jvm)

    id("earth.terrarium.cloche") version "0.16.21-dust"
}

repositories {
    cloche.librariesMinecraft()

    mavenCentral()
    google()

    maven("https://thedarkcolour.github.io/KotlinForForge/") { name = "KFF" }
    maven("https://maven.impactdev.net/repository/development/") { name = "Cobblemon" }

    cloche {
        main()

        mavenNeoforged()
        mavenNeoforgedMeta()
        mavenFabric()

        mavenParchment()
    }
}

cloche {
    metadata {
        val id: String by project
        val modName: String by project
        val license: String by project
        val description: String by project
        val authors: String by project

        icon = "donotthesnack.png"

        modId = id
        name = modName
        this.license = license
        this.description = description

        authors.split(',').map { it.trim() }.forEach { author(it) }

        dependency("cobblemon", libs.versions.cobblemon.get())
    }

    minecraftVersion = libs.versions.minecraft.get()

    mappings {
        official()
        parchment(libs.versions.parchment.get())
    }

    common {
        mixins.from(file("src/common/main/donotthesnack.mixins.json"))
    }

    neoforge {
        loaderVersion = libs.versions.neoforge.loader.get()

        metadata {
            modLoader = "kotlinforforge"
            loaderVersion("5")

            dependency("kotlinforforge", libs.versions.kotlin.neoforge.get(), environment = CommonMetadata.Environment.Server)
        }

        dependencies {
            modImplementation(libs.kotlin.neoforge)
            modImplementation(libs.cobblemon.neoforge)
        }
    }

    fabric {

        loaderVersion = libs.versions.fabric.loader.get()

        includedClient()

        metadata {
            entrypoint("main") {
                value = "xyz.milosworks.donotthesnack.DoNotTheSnackFabric"
                adapter = "kotlin"
            }

            dependency("fabric-language-kotlin", libs.versions.kotlin.fabric.get())
        }

        dependencies {
            fabricApi(libs.versions.fabric.api.get())

            modImplementation(libs.kotlin.fabric)
            modImplementation(libs.cobblemon.fabric)
        }
    }

    targets.all {
        runs {
            client {
                arguments.addAll("--username", "Vyrek_", "--quickPlaySingleplayer", "Test")

                jvmArguments("-Dmixin.debug.verbose=true", "-Dmixin.debug.export=true\"")
            }

        }
    }
}

kotlin {
    jvmToolchain(21)
}