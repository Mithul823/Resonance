pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(org.gradle.api.initialization.dsl.RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "resonance"
include(
    ":apps:android",
    ":packages:domain",
    ":packages:playback",
    ":packages:library",
    ":packages:providers",
    ":packages:source-resolver",
    ":packages:recommendations",
    ":packages:shared"
)
