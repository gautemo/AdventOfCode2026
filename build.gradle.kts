plugins {
    kotlin("jvm") version "2.4.21"
    id("de.infix.testBalloon") version "1.2.0"
}

group = "dev.gaute"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("tools.aqua:z3-turnkey:5.3.3")
    testImplementation(kotlin("test"))
    testImplementation("de.infix.testBalloon:testBalloon-framework-core:1.2.0")
}

kotlin {
    jvmToolchain(26)
}

tasks.test {
    useJUnitPlatform()
}