group = "me.markhc"
version = "4.0.0-RC1"
description = "A misc feature bot for TheProgrammersHangout"

plugins {
    kotlin("jvm") version "2.5.0"
    kotlin("plugin.serialization") version "2.5.0"
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("me.jakejmattson:DiscordKt:0.24.0")
}

tasks {
    kotlin {
        jvmToolchain(17)
    }

    compileKotlin {
        doLast("writeProperties") {}
    }

    register<WriteProperties>("writeProperties") {
        property("name", project.name)
        property("description", project.description.toString())
        property("version", version.toString())
        property("url", "https://github.com/the-programmers-hangout/HangoutBot")
        destinationFile = file("src/main/resources/bot.properties")
    }

    shadowJar {
        archiveFileName.set("HangoutBot.jar")
        manifest {
            attributes("Main-Class" to "me.markhc.hangoutbot.MainKt")
        }
    }
}
