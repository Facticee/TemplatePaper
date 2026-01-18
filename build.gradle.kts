import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.2.21"
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.19"
    id("xyz.jpenilla.run-paper") version "3.0.2"
    // id("com.modrinth.minotaur") version "2.8.10"
    id("com.gradleup.shadow") version "9.2.2"
}

group = "/"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://papermc.io/repo/repository/maven-public/")
}

dependencies {
    paperweight.paperDevBundle("1.21.11-R0.1-SNAPSHOT")
    shadow("dev.jorel:commandapi-kotlin-paper:11.0.0")
    shadow("dev.jorel:commandapi-paper-shade:11.0.0")
    // shadow(files("libraries/my-textlib-1.0.0.jar")) für mich
    shadow(kotlin("stdlib"))
    
}

tasks {
    named<ShadowJar>("shadowJar") {
        configurations = listOf(project.configurations.getByName("shadow"))
        // relocate("dev.jorel.commandapi", "io.github.facticee.libs.commandapi") ...
        mergeServiceFiles()
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }

    assemble {
        dependsOn(named("shadowJar"))
    }

    build {
        dependsOn(named("shadowJar"))
    }
}

kotlin {
    jvmToolchain(21)

    tasks {
        compileKotlin {
            compilerOptions.jvmTarget.set(JvmTarget.JVM_21)
        }
        compileJava {
            options.encoding = "UTF-8"
            options.release.set(21)
        }
    }
}
