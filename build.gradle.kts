group = "io.github.smyrgeorge"
version = "0.4.0"

plugins {
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.pubhish) apply false
    alias(libs.plugins.dokka) apply false
    alias(libs.plugins.kotlin.jvm)
}

repositories {
    mavenCentral()
}

subprojects {
    group = rootProject.group
    version = rootProject.version

    repositories {
        mavenCentral()
    }
}
dependencies {
  implementation(kotlin("stdlib-jdk8"))
}
kotlin {
  jvmToolchain(8)
}