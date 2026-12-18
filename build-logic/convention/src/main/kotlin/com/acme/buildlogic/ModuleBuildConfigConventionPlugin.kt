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

import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.register
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/** Convention plugin that generates an `internal object ModuleBuildConfig` for a module. */
class ModuleBuildConfigConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            val taskName = "moduleBuildConfig"
            val rootName = rootProject.name
            val projectId = target.name
            val moduleBuildConfigTask =
                tasks.register<GenerateModuleBuildConfigTask>(taskName) {
                    description = "Creates a '$taskName' for each module."
                    rootProjectName.set(rootName)
                    moduleId.set(projectId)
                    moduleGroup.set(target.provider { target.group.toString() })
                    moduleVersion.set(target.provider { target.version.toString() })
                    moduleDescription.set(target.provider { target.description.orEmpty() })
                    outputDir.set(target.layout.buildDirectory.dir("generated/source/$taskName/kotlin"))
                }

            val generatedSourceDir = moduleBuildConfigTask.flatMap { it.outputDir }

            pluginManager.withPlugin("org.jetbrains.kotlin.multiplatform") {
                extensions.configure<KotlinMultiplatformExtension> {
                    sourceSets.named("commonMain") {
                        kotlin.srcDir(generatedSourceDir)
                    }
                }
            }
            pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
                extensions.configure<KotlinJvmProjectExtension> {
                    sourceSets.named("main") {
                        kotlin.srcDir(generatedSourceDir)
                    }
                }
            }
        }
    }
}

/** Cacheable task that generates `ModuleBuildConfig.kt` from module metadata. */
@CacheableTask
abstract class GenerateModuleBuildConfigTask : DefaultTask() {
    @get:Input
    abstract val rootProjectName: Property<String>

    @get:Input
    abstract val moduleId: Property<String>

    @get:Input
    abstract val moduleGroup: Property<String>

    @get:Input
    abstract val moduleVersion: Property<String>

    @get:Input
    abstract val moduleDescription: Property<String>

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generate() {
        val rootName = rootProjectName.get()
        val id = moduleId.get()
        val group = moduleGroup.get()
        val version = moduleVersion.get()
        val description = moduleDescription.get()

        if (rootName == group) {
            throw GradleException(
                "Project 'group' must be specified in '$id/build.gradle.kts' " +
                    "and must be different than '$rootName' (root-project name)",
            )
        }
        if (group.isBlank()) {
            throw GradleException(
                "Project 'group' must be specified in '$id/build.gradle.kts' and must be a valid package name",
            )
        }
        if (version.isBlank() || version == Project.DEFAULT_VERSION) {
            throw GradleException(
                "Project 'version' must be specified in '$id/build.gradle.kts'",
            )
        }
        if (description.isBlank()) {
            throw GradleException(
                "Project 'description' must be specified in '$id/build.gradle.kts'",
            )
        }

        val buildConfigName = "ModuleBuildConfig"
        val pkgDirs = group.replace(".", "/")
        val outputDirectory = outputDir.get().asFile
        outputDirectory.deleteRecursively()
        val buildConfigFile = outputDirectory.resolve("$pkgDirs/$buildConfigName.kt")
        buildConfigFile.parentFile.mkdirs()
        buildConfigFile.writeText(
            """
            |package $group
            |
            |/** Build configuration for module `$id` ($description). */
            |internal object $buildConfigName {
            |    /** Module Identifier - from `$id/build.gradle.kts` module `name`. */
            |    const val MODULE_ID: String = "$id"
            |    /** Module Name - from `$id/build.gradle.kts` module `description`. */
            |    const val MODULE_NAME: String = "$description"
            |    /** Module Version - from `$id/build.gradle.kts` module `version`.  */
            |    const val MODULE_VERSION: String = "$version"
            |    /** Module Group - from `$id/build.gradle.kts` module `group`.  */
            |    const val MODULE_GROUP: String = "$group"
            |}
            """.trimMargin(),
        )
    }
}
