plugins {
    kotlin("jvm")
}

dependencies {
    implementation(project(":packages:domain"))
    implementation(project(":packages:providers"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.2")
}

tasks.test {
    useJUnitPlatform()
}
