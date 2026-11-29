import org.teavm.gradle.api.OptimizationLevel

plugins {
    id("com.github.xpenatan.gdx-teavm") version "1.6.2"
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

gdxTeaVM {
    js {
        mainClass.set("repro.ArrayBufferViewCast")
        strict.set(true)
        optimization.set(OptimizationLevel.NONE)
        obfuscated.set(false)
        devServer.enabled.set(false)
        serverPort.set(8088)
    }
}
