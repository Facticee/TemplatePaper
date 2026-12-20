import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.2.21"
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.24"
    id("xyz.jpenilla.run-paper") version "3.0.2"
    id("com.gradleup.shadow") version "9.2.2"
}

group = "io.github.facticee"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    paperweight.paperDevBundle("26.2.build.+")
    shadow("dev.jorel:commandapi-kotlin-paper:11.0.0")
    shadow("dev.jorel:commandapi-paper-shade:11.0.0")
    shadow(kotlin("stdlib"))
}

tasks {
    named<ShadowJar>("shadowJar") {
        configurations = listOf(project.configurations.getByName("shadow"))
        mergeServiceFiles()
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }
    assemble { dependsOn(named("shadowJar")) }
    build { dependsOn(named("shadowJar")) }
}

kotlin {
    jvmToolchain(25)
    compilerOptions.jvmTarget.set(JvmTarget.JVM_25)
}

tasks.compileJava {
    options.encoding = "UTF-8"
    options.release.set(25)
}
