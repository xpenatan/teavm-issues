plugins {
    application
    id("org.teavm") version "0.17.0-dev-8"
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

application {
    mainClass.set("repro.CatchRetry")
}

teavm.all {
    mainClass.set(application.mainClass)
}
