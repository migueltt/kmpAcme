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
    alias(libs.plugins.convention.kmp.library)
    alias(libs.plugins.convention.kmp.compose)
    alias(libs.plugins.convention.module.buildconfig)
}

group = "com.acme.kmp.compose"
description = "Acme KMP Compose"
version = "0.1.0"

kotlin {
    android {
        namespace = project.group.toString()
    }

    // If iOS cannot import 'import KmpCompose' in 'ContentView.swift'
    // val xcFramework = XCFramework("KmpCompose")
    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            // Required since the module is 'kmpCompose'
            baseName = "KmpCompose"
            isStatic = true
            // If iOS cannot import 'import KmpCompose' in 'ContentView.swift'
            // xcFramework.add(this)
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.kmpShared)
            implementation(libs.bundles.compose.multiplatform)
            implementation(libs.bundles.compose.lifecycle)
            implementation(libs.bundles.compose.navigation)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        getByName("androidDeviceTest").dependencies {
            implementation(libs.androidx.testRunner)
        }
    }
}

dependencies {
    // Required for Android Studio built-in Preview for components under `commonMain`.
    androidRuntimeClasspath(libs.compose.ui.tooling)
}
