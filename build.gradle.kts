plugins {
    kotlin("jvm") version "1.9.10" apply false
    kotlin("android") version "1.9.10" apply false
    id("com.android.application") version "8.1.0" apply false
    id("org.jlleitschuh.gradle.ktlint") version "11.6.0" apply false
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
