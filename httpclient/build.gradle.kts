plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

kotlin {
    jvmToolchain(17)
    jvm()
    iosX64()
    iosArm64()
    iosSimulatorArm64()
    sourceSets {
        commonMain {
            dependencies {
                api(libs.ktor)
                api(libs.ktor.serialization)
                api(libs.ktor.content.negotiation)
            }
        }
        jvmMain {
            dependencies {
                api(libs.ktor.cio)
            }
        }
        iosMain {
            dependencies {
                api(libs.ktor.darwin)
            }
        }
        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
                implementation(libs.ktor.mock)
            }
        }
    }
}
