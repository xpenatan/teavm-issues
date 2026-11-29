plugins {
    java
    id("org.teavm") version "0.17.0-dev-8"
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.teavm:teavm-junit:0.17.0-dev-8")
}

tasks.test {
    systemProperty("teavm.junit.js", "true")
    systemProperty("teavm.junit.js.runner", "browser-chrome")
    systemProperty("teavm.junit.wasm-gc", "true")
    systemProperty("teavm.junit.wasm-gc.runner", "browser-chrome")
    testLogging.showStandardStreams = true
    testLogging.exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
}
