import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.mikepenz.aboutlibraries.plugin.android")
}

android {
    namespace = "test.com.github.www.sls1005.filesaver"
    compileSdk = 37

    defaultConfig {
        applicationId = "test.com.github.www.sls1005.filesaver"
        minSdk = 21
        targetSdk = 37
        versionCode = 19
        versionName = "3.3.0"
        vectorDrawables {
            useSupportLibrary = true
        }
    }
    androidResources {
        generateLocaleConfig = true
        localeFilters += arrayOf("en", "en-rGB", "en-rUS", "zh-rCN", "zh-rHK", "zh-rTW")
    }
    signingConfigs {
        register("release") {
            enableV2Signing = true
            enableV3Signing = true
            enableV4Signing = true
        }
    }
    buildTypes {
        release {
            optimization {
                enable = true
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

kotlin {
    target {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
    }
}

dependencies {
    //noinspection GradleDependency
    implementation("androidx.core:core-ktx:1.17.0")
    //noinspection GradleDependency
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.4")
    //noinspection GradleDependency
    implementation("androidx.activity:activity-compose:1.11.0")
    //noinspection GradleDependency
    implementation(platform("androidx.compose:compose-bom:2025.11.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.documentfile:documentfile:1.1.0")
    //noinspection GradleDependency
    implementation("com.google.android.material:material:1.13.0")
    //noinspection NewerVersionAvailable
    implementation("com.mikepenz:aboutlibraries-core:13.1.0") // This version is carefully selected; it cannot be higher, while the plugin version cannot be lower and must be higher (so this would be lower than plugin version).
    //noinspection NewerVersionAvailable
    implementation("com.mikepenz:aboutlibraries-compose-m3:13.1.0")
}

arrayOf(
    tasks.register<Copy>("Include license") {
        include("LICENSE")
        from("..")
        into("src/main/assets/")
    },
    tasks.register<Copy>("Update English strings") {
        include("strings.xml")
        from("src/main/res/values")
        into("src/main/res/values-en")
    }
).forEach {
    val task = it.get()
    afterEvaluate {
        tasks.named("preReleaseBuild") {
            dependsOn(task)
        }
    }
}
