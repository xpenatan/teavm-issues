pluginManagement {
    repositories {
        maven("https://teavm.org/maven/repository/")
        gradlePluginPortal()
        mavenCentral()
    }
}
dependencyResolutionManagement {
    repositories {
        maven("https://teavm.org/maven/repository/")
        mavenCentral()
    }
}
rootProject.name = "wasm-catch-retry"
