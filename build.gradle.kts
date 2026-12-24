/*
 * Copyright 2026 CodeMatters, Lda.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file
 * except in compliance with the License. You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */

@file:Suppress("RemoveRedundantQualifierName")

import io.spine.dependency.boms.BomsPlugin
import io.spine.dependency.build.Dokka
import io.spine.dependency.build.JSpecify
import io.spine.dependency.kotlinx.AtomicFu
import io.spine.dependency.kotlinx.Coroutines
import io.spine.dependency.lib.Grpc
import io.spine.dependency.lib.Jackson
import io.spine.dependency.lib.JacksonV2
import io.spine.dependency.lib.Kotlin
import io.spine.dependency.lib.KotlinPoet
import io.spine.dependency.lib.Protobuf
import io.spine.dependency.local.Base
import io.spine.dependency.local.Compiler
import io.spine.dependency.local.CoreJvm
import io.spine.dependency.local.Logging
import io.spine.dependency.local.Time
import io.spine.dependency.local.ToolBase
import io.spine.dependency.local.Validation
import io.spine.gradle.checkstyle.CheckStyleConfig
import io.spine.gradle.javadoc.JavadocConfig
import io.spine.gradle.publish.IncrementGuard
import io.spine.gradle.publish.PublishingRepos
import io.spine.gradle.publish.PublishingRepos.gitHub
import io.spine.gradle.publish.spinePublishing
import io.spine.gradle.repo.standardToSpineSdk
import io.spine.gradle.report.license.LicenseReporter
import io.spine.gradle.report.pom.PomGenerator
import io.spine.tools.core.jvm.gradle.coreJvmOptions

buildscript {
    apply(from = "$projectDir/version.gradle.kts")
    standardSpineSdkRepositories()

    dependencies {
        // Put the plugin before in the classpath to avoid complaints about the version.
        classpath(io.spine.dependency.build.Ksp.gradlePlugin)
        classpath(io.spine.dependency.local.Compiler.pluginLib)
        classpath(io.spine.dependency.local.CoreJvmCompiler.gradlePlugin)
    }

    configurations {
        all {
            resolutionStrategy {
                force(
                    io.spine.dependency.lib.Kotlin.bom,
                    io.spine.dependency.kotlinx.Coroutines.bom,
                    io.spine.dependency.kotlinx.AtomicFu.lib,
                    io.spine.dependency.build.Dokka.BasePlugin.lib,
                    io.spine.dependency.local.Base.lib,

                    // Gradle pins `org.jetbrains:annotations` on a build script classpath
                    // to the version its embedded Kotlin uses (`strictly 13.0`), while
                    // `kotlinx-coroutines` requests a later one. Forcing the pinned
                    // version resolves the conflict.
                    "org.jetbrains:annotations:13.0",
                )
            }
        }
    }
}

plugins {
    `jvm-module`
    protobuf
    ksp
    `module-testing`
}
apply<BomsPlugin>()

// Cannot use `id()` syntax for CoreJvm Compiler because it's not yet published to the Plugin Portal
// and is added to the build classpath via the `buildScript` block above.
apply(plugin = "io.spine.core-jvm")

// This library provides data types only, so it is neither a client nor a server.
// Discard the default `SERVER` kind, so that the plugin adds no CoreJvm library.
coreJvmOptions.module.kind.unsetConvention()

apply<IncrementGuard>()

apply(from = "$projectDir/version.gradle.kts")
val versionToPublish = extra["versionToPublish"] as String

group = "io.spine"
version = versionToPublish

repositories {
    standardToSpineSdk()
}

configurations {
    forceVersions()
    excludeProtobufLite()

    all {
        resolutionStrategy {
            Grpc.forceArtifacts(project, this@all, this@resolutionStrategy)
            Jackson.forceArtifacts(project, this@all, this@resolutionStrategy)
            Jackson.DataType.forceArtifacts(project, this@all, this@resolutionStrategy)
            Jackson.DataFormat.forceArtifacts(project, this@all, this@resolutionStrategy)
            // The Jackson 2.x line (`com.fasterxml.*`) still arrives through
            // floor artifacts and the IntelliJ Platform; the helpers above
            // cover only the 3.x (`tools.jackson.*`) family.
            JacksonV2.Core.forceArtifacts(project, this@all, this@resolutionStrategy)
            JacksonV2.DataType.forceArtifacts(project, this@all, this@resolutionStrategy)
            JacksonV2.DataFormat.forceArtifacts(project, this@all, this@resolutionStrategy)
            JacksonV2.Module.forceArtifacts(project, this@all, this@resolutionStrategy)
            JacksonV2.Junior.forceArtifacts(project, this@all, this@resolutionStrategy)
            force(
                Coroutines.bom,
                AtomicFu.lib,
                Grpc.bom,
                Jackson.bom,
                // The 2.x BOM and the `spine-format` floor still reach the
                // plugin-managed `:spineCompiler` classpath.
                JacksonV2.bom,
                Base.format,
                // `auto-service-ksp` pulls the 1.x line onto the KSP
                // processor classpath; the baseline is 2.x. The `-jvm`
                // variant is the one that actually conflicts and has no
                // accessor of its own.
                KotlinPoet.lib,
                KotlinPoet.ksp,
                KotlinPoet.lib.replace(":kotlinpoet:", ":kotlinpoet-jvm:"),
                Base.annotations,
                Base.lib,
                Base.environment,
                Compiler.api,
                CoreJvm.server,
                Dokka.BasePlugin.lib,
                Jackson.annotations,
                JSpecify.annotations,
                Kotlin.bom,
                Logging.lib,
                Protobuf.compiler,
                ToolBase.gradlePluginApi,
                ToolBase.jvmTools,
                ToolBase.pluginBase,
                ToolBase.protobufSetupPlugins,
                ToolBase.psiJava,
                Validation.runtime,
                Validation.javaBundle,
                Time.lib,
                Time.javaExtensions,
            )
        }
    }
}

dependencies {
    implementation(Base.lib)
    implementation(Validation.runtime)
}

spinePublishing {
    destinations = setOf(
        gitHub("base-types"),
        PublishingRepos.cloudArtifactRegistry
    )
}

project.configureTaskDependencies()

CheckStyleConfig.applyTo(project)
JavadocConfig.applyTo(project)
PomGenerator.applyTo(project)
LicenseReporter.generateReportIn(project)
LicenseReporter.mergeAllReports(project)
