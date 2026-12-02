plugins {
    application
    id("com.github.xpenatan.gdx-teavm") version "4f1a507-SNAPSHOT"
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

application {
    mainClass.set("repro.CatchRetry")
}

tasks.register("runJvm") {
    group = "application"
    description = "Run the retry example on the JVM."
    dependsOn(tasks.run)
}

gdxTeaVM {
    webDefaults {
        mainClass.set(application.mainClass)
        obfuscated.set(false)
    }
    js { serverPort.set(8086) }
    wasm { serverPort.set(8087) }
}
