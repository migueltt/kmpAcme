/*
 *    Copyright 2026 migueltt and/or Contributors
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.convention.kotlin.options)
}

group = "com.acme.mobile.app"
description = "Acme Android Mobile App"

kotlin {
    dependencies {
        implementation(projects.kmpCompose)
        implementation(libs.androidx.compose.activity)

        // Added to allow references to specific compose components
        implementation(libs.compose.foundation)
        implementation(libs.compose.material3)

        testImplementation(libs.kotlin.test.junit)
        androidTestImplementation(libs.bundles.android.test)

        // Not really required - all @Preview's should be in kmpCompose
        // Enable to use `@Preview` and `AndroidUiModes`
        implementation(libs.compose.ui.tooling.preview)
        debugImplementation(libs.compose.ui.tooling)
    }
}

android {
    namespace = group.toString()
    compileSdk {
        version =
            release(
                libs.versions.androidSdkCompile
                    .get()
                    .toInt(),
            ) {
                minorApiLevel =
                    libs.versions.androidSdkCompileMinor
                        .get()
                        .toInt()
            }
    }
    defaultConfig {
        applicationId = group.toString()
        minSdk =
            libs.versions.androidSdkMin
                .get()
                .toInt()
        targetSdk =
            libs.versions.androidSdkTarget
                .get()
                .toInt()
        versionCode = 1
        versionName = project(":kmpCompose").version.toString()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}
