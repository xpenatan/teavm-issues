import org.teavm.gradle.api.OptimizationLevel

plugins {
    id("com.github.xpenatan.gdx-teavm") version "1.6.2"
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

gdxTeaVM {
    webDefaults {
        mainClass.set("repro.ArrayBufferViewCast")
        strict.set(true)
        optimization.set(OptimizationLevel.NONE)
        obfuscated.set(false)
    }

    js {
        serverPort.set(8088)
    }

    wasm {
        serverPort.set(8089)
    }
}
