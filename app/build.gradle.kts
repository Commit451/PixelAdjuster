plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.commit451.pixeladjustor.sample"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.commit451.pixeladjustor.sample"
        minSdk = 21
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = false
    }
}


dependencies {
    implementation(libs.appcompat)
    implementation(project(":pixeladjuster"))
}
