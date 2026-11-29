plugins {
    id("com.github.xpenatan.gdx-teavm") version "1c1aeda-SNAPSHOT"
}

dependencies {
    implementation("com.badlogicgames.gdx:gdx:1.14.2")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

gdxTeaVM {
    webDefaults {
        mainClass.set("repro.SimpleJsonRepro")
        obfuscated.set(false)
    }
    js { serverPort.set(8084) }
    wasm { serverPort.set(8085) }
}
