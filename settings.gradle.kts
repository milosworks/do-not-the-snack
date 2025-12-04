pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()

        maven {
            name = "Cloche"
            url = uri("https://maven.msrandom.net/repository/cloche")
        }
        maven("https://raw.githubusercontent.com/SettingDust/cloche/refs/heads/maven-repo/")
        maven("https://raw.githubusercontent.com/SettingDust/minecraft-codev/refs/heads/maven-repo/")
        maven("https://raw.githubusercontent.com/SettingDust/jvm-multiplatform/refs/heads/maven-repo/")
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "donotthesnack"

