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

package com.acme.buildlogic

import com.diffplug.gradle.spotless.SpotlessExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/** Convention plugin configuring Spotless + ktlint for Kotlin sources and Gradle scripts. */
class SpotlessConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            // This is using the actual `spotless` plugin
            pluginManager.apply(libs.pluginId("spotless"))

            extensions.configure<SpotlessExtension> {
                kotlin {
                    target("**/*.kt")
                    targetExclude("**/build/**/*.kt")
                    ktlint()
                        .editorConfigOverride(
                            // See https://pinterest.github.io/ktlint/1.8.0/rules/standard/
                            mapOf(
                                "ktlint_code_style" to "ktlint_official",
                                "ktlint_standard_when-entry-bracing" to "disabled",
                                "ktlint_standard_no-unused-imports" to "enabled",
                                "ktlint_function_naming_ignore_when_annotated_with" to "Composable",
                                "ij_kotlin_line_break_after_multiline_when_entry" to "false",
                                "ij_kotlin_imports_layout" to
                                    "*,|,com.acme.kmp.shared.kmpshared.**,|,com.acme.kmp.compose.kmpcompose.**,|,com.acme.**",
                                "indent_size" to 4,
                                "max_line_length" to 120,
                            ),
                        )
                    trimTrailingWhitespace()
                    endWithNewline()
                    leadingTabsToSpaces(4)
                }
                kotlinGradle {
                    target("**/*.gradle.kts")
                    targetExclude("**/build/**/*.gradle.kts")
                    ktlint().editorConfigOverride(
                        // See https://pinterest.github.io/ktlint/1.8.0/rules/standard/
                        mapOf(
                            "ktlint_code_style" to "ktlint_official",
                            "ktlint_standard_when-entry-bracing" to "disabled",
                            "ktlint_standard_no-unused-imports" to "enabled",
                            "ij_kotlin_line_break_after_multiline_when_entry" to "false",
                            "indent_size" to 4,
                            "max_line_length" to 120,
                        ),
                    )
                    trimTrailingWhitespace()
                    endWithNewline()
                    leadingTabsToSpaces(4)
                }
            }
        }
    }
}
