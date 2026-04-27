import org.jetbrains.kotlin.gradle.plugin.mpp.apple.XCFramework

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.skie)
}

kotlin {
    jvmToolchain(17)

    val xcf = XCFramework("Shared")

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { target ->
        target.binaries.framework {
            baseName = "Shared"
            isStatic = true
            xcf.add(this)

            export(project(":foundations"))
            export(project(":money-component"))
            export(project(":user-component"))
            export(project(":product-component"))
            export(project(":wishlist-component"))
            export(project(":cart-component"))
            export(project(":cache"))
            export(project(":httpclient"))
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                api(project(":foundations"))
                api(project(":money-component"))
                api(project(":user-component"))
                api(project(":product-component"))
                api(project(":wishlist-component"))
                api(project(":cart-component"))
                api(project(":cache"))
                api(project(":httpclient"))
            }
        }
        iosMain {
            dependencies {
                implementation(libs.ktor.darwin)
                implementation(libs.multiplatform.settings)
                implementation(libs.multiplatform.settings.serialization)
                implementation(libs.kotlin.serialization)
            }
        }
    }
}
