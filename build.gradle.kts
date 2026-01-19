plugins {
    kotlin("jvm") version "2.2.21"
}

group = "io.github.le"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(
        files(
            "libs/remote-core-1.0.0-alpha02.jar",
            "libs/remote-creation-core-1.0.0-alpha02.jar",
            "libs/remote-creation-compose-1.0.0-alpha02.jar",
            "libs/remote-creation-android-1.0.0-alpha02.jar",
            "libs/remote-creation-jvm-1.0.0-alpha02.jar",
        )
    )
    implementation(kotlin("stdlib-jdk8"))
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}