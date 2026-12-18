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

import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "com.acme.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_21
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.spotless.gradlePlugin)
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    // `register("<name>") {...}` uses any arbitrary unique name.
    // Keeping the same as in `libs.versions.toml` for consistency only.
    plugins {
        register("convention-spotless") {
            id =
                libs.plugins.convention.spotless
                    .get()
                    .pluginId
            implementationClass = "com.acme.buildlogic.SpotlessConventionPlugin"
        }
        register("convention-module-buildconfig") {
            id =
                libs.plugins.convention.module.buildconfig
                    .get()
                    .pluginId
            implementationClass = "com.acme.buildlogic.ModuleBuildConfigConventionPlugin"
        }
        register("convention-kotlin-options") {
            id =
                libs.plugins.convention.kotlin.options
                    .get()
                    .pluginId
            implementationClass = "com.acme.buildlogic.KotlinOptionsConventionPlugin"
        }
        register("convention-kmp-library") {
            id =
                libs.plugins.convention.kmp.library
                    .get()
                    .pluginId
            implementationClass = "com.acme.buildlogic.KmpLibraryConventionPlugin"
        }
        register("convention-kmp-compose") {
            id =
                libs.plugins.convention.kmp.compose
                    .get()
                    .pluginId
            implementationClass = "com.acme.buildlogic.KmpComposeConventionPlugin"
        }
    }
}
