plugins {
    id("io.github.smyrgeorge.readline4k.multiplatform.lib")
    id("io.github.smyrgeorge.readline4k.publish")
    id("io.github.smyrgeorge.readline4k.dokka")
}

kotlin {

    jvm()

    @Suppress("unused")
    sourceSets {
        configureEach {
            languageSettings.progressiveMode = true
        }
        commonMain{
            dependencies {
                implementation(libs.kotlinx.io.core)
            }
        }
        nativeTest {
            dependencies {
                implementation(libs.kotlin.test)
                implementation(libs.assertk)
            }
        }
    }
}
