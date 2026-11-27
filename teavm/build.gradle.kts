plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.serialization") version "2.4.21"
    id("com.github.xpenatan.gdx-teavm") version "15de980-SNAPSHOT"
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation("com.badlogicgames.gdx:gdx:1.14.2")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
}

gdxTeaVM {
    wasm {
        mainClass.set("repro.ReproKt")
        outOfProcess.set(true)
        processMemory.set(1024)
    }
}
