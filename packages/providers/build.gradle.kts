plugins {
    kotlin("jvm")
}

dependencies {
    implementation(project(":packages:domain"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.2")
}

tasks.test {
    useJUnitPlatform()
}
