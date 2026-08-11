plugins {
    kotlin("jvm") version "2.2.20"
    application
}

group = "chandamissa"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("io.github.palex65:CanvasLib-jvm:1.0.2")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("application.MainKt")
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}