import org.gradle.kotlin.dsl.maven

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://central.sonatype.com/repository/maven-snapshots/") {
            mavenContent { snapshotsOnly() }
        }
        maven {
            url = uri("https://teavm.org/maven/repository/")
        }
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://central.sonatype.com/repository/maven-snapshots/") {
            mavenContent { snapshotsOnly() }
        }
        maven {
            url = uri("https://teavm.org/maven/repository/")
        }
    }
}

rootProject.name = "teavm-kotlin-serialization"
include(":teavm")
