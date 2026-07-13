plugins {
    id("io.micronaut.application") version "5.0.2" apply false
    id("com.gradleup.shadow") version "9.5.1" apply false
    id("io.micronaut.aot") version "5.0.2" apply false
}

allprojects {
    group = "com.example"
    version = "0.1"

    repositories {
        mavenCentral()
    }
}
