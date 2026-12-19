@file:Suppress("UnstableApiUsage")
@file:Suppress("UnstableApiUsage")
@file:Suppress("UnstableApiUsage")



plugins {
plugins {
plugins {
    alias(libs.plugins.agp.app)
    alias(libs.plugins.agp.app)
    alias(libs.plugins.agp.app)
    alias(libs.plugins.androidx.baselineprofile)
    alias(libs.plugins.androidx.baselineprofile)
    alias(libs.plugins.androidx.baselineprofile)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.lsplugin.apksign)
    alias(libs.plugins.lsplugin.apksign)
    alias(libs.plugins.lsplugin.apksign)
    alias(libs.plugins.aboutLibraries)
    alias(libs.plugins.aboutLibraries)
    alias(libs.plugins.aboutLibraries)
    id("kotlin-parcelize")
    id("kotlin-parcelize")
    id("kotlin-parcelize")
}
}
}



val androidCompileSdkVersion = rootProject.extra["androidCompileSdkVersion"] as Int
val androidCompileSdkVersion = rootProject.extra["androidCompileSdkVersion"] as Int
val androidCompileSdkVersion = rootProject.extra["androidCompileSdkVersion"] as Int
val androidCompileSdkMinorVersion = rootProject.extra["androidCompileSdkMinorVersion"] as Int
val androidCompileSdkMinorVersion = rootProject.extra["androidCompileSdkMinorVersion"] as Int
val androidCompileSdkMinorVersion = rootProject.extra["androidCompileSdkMinorVersion"] as Int
val androidCompileNdkVersion = rootProject.extra["androidCompileNdkVersion"] as String
val androidCompileNdkVersion = rootProject.extra["androidCompileNdkVersion"] as String
val androidCompileNdkVersion = rootProject.extra["androidCompileNdkVersion"] as String
val androidBuildToolsVersion = rootProject.extra["androidBuildToolsVersion"] as String
val androidBuildToolsVersion = rootProject.extra["androidBuildToolsVersion"] as String
val androidBuildToolsVersion = rootProject.extra["androidBuildToolsVersion"] as String
val androidMinSdkVersion = rootProject.extra["androidMinSdkVersion"] as Int
val androidMinSdkVersion = rootProject.extra["androidMinSdkVersion"] as Int
val androidMinSdkVersion = rootProject.extra["androidMinSdkVersion"] as Int
val androidTargetSdkVersion = rootProject.extra["androidTargetSdkVersion"] as Int
val androidTargetSdkVersion = rootProject.extra["androidTargetSdkVersion"] as Int
val androidTargetSdkVersion = rootProject.extra["androidTargetSdkVersion"] as Int
val androidSourceCompatibility = rootProject.extra["androidSourceCompatibility"] as JavaVersion
val androidSourceCompatibility = rootProject.extra["androidSourceCompatibility"] as JavaVersion
val androidSourceCompatibility = rootProject.extra["androidSourceCompatibility"] as JavaVersion
val androidTargetCompatibility = rootProject.extra["androidTargetCompatibility"] as JavaVersion
val androidTargetCompatibility = rootProject.extra["androidTargetCompatibility"] as JavaVersion
val androidTargetCompatibility = rootProject.extra["androidTargetCompatibility"] as JavaVersion
val managerVersionCode = rootProject.extra["managerVersionCode"] as Int
val managerVersionCode = rootProject.extra["managerVersionCode"] as Int
val managerVersionCode = rootProject.extra["managerVersionCode"] as Int
val managerVersionName = rootProject.extra["managerVersionName"] as String
val managerVersionName = rootProject.extra["managerVersionName"] as String
val managerVersionName = rootProject.extra["managerVersionName"] as String
val managerPackageName = rootProject.extra["managerPackageName"] as String
val managerPackageName = rootProject.extra["managerPackageName"] as String
val managerPackageName = rootProject.extra["managerPackageName"] as String
val managerName = rootProject.extra["managerName"] as String
val managerName = rootProject.extra["managerName"] as String
val managerName = rootProject.extra["managerName"] as String



apksign {
apksign {
apksign {
    storeFileProperty = "KEYSTORE_FILE"
    storeFileProperty = "KEYSTORE_FILE"
    storeFileProperty = "KEYSTORE_FILE"
    storePasswordProperty = "KEYSTORE_PASSWORD"
    storePasswordProperty = "KEYSTORE_PASSWORD"
    storePasswordProperty = "KEYSTORE_PASSWORD"
    keyAliasProperty = "KEY_ALIAS"
    keyAliasProperty = "KEY_ALIAS"
    keyAliasProperty = "KEY_ALIAS"
    keyPasswordProperty = "KEY_PASSWORD"
    keyPasswordProperty = "KEY_PASSWORD"
    keyPasswordProperty = "KEY_PASSWORD"
}
}
}



val baseCFlags = listOf(
val baseCFlags = listOf(
val baseCFlags = listOf(
    "-Wall", "-Qunused-arguments", "-fvisibility=hidden", "-fvisibility-inlines-hidden",
    "-Wall", "-Qunused-arguments", "-fvisibility=hidden", "-fvisibility-inlines-hidden",
    "-Wall", "-Qunused-arguments", "-fvisibility=hidden", "-fvisibility-inlines-hidden",
    "-fno-exceptions", "-fno-stack-protector", "-fomit-frame-pointer",
    "-fno-exceptions", "-fno-stack-protector", "-fomit-frame-pointer",
    "-fno-exceptions", "-fno-stack-protector", "-fomit-frame-pointer",
    "-Wno-builtin-macro-redefined", "-Wno-unused-value", "-D__FILE__=__FILE_NAME__",
    "-Wno-builtin-macro-redefined", "-Wno-unused-value", "-D__FILE__=__FILE_NAME__",
    "-Wno-builtin-macro-redefined", "-Wno-unused-value", "-D__FILE__=__FILE_NAME__",
)
)
)
val baseCppFlags = baseCFlags + "-fno-rtti"
val baseCppFlags = baseCFlags + "-fno-rtti"
val baseCppFlags = baseCFlags + "-fno-rtti"



val isReleaseTask =
val isReleaseTask =
val isReleaseTask =
    project.gradle.startParameter.taskNames.any { it.contains("Release", ignoreCase = true) }
    project.gradle.startParameter.taskNames.any { it.contains("Release", ignoreCase = true) }
    project.gradle.startParameter.taskNames.any { it.contains("Release", ignoreCase = true) }



android {
android {
android {
    namespace = "org.rebakasu.sam"
    namespace = "org.ReBakaSU.ReBakaSU"
    namespace = "org.bakasu.bakasu"



    buildTypes {
    buildTypes {
    buildTypes {
        debug {
        debug {
        debug {
            applicationIdSuffix = ".debug"
            applicationIdSuffix = ".debug"
            applicationIdSuffix = ".debug"
            externalNativeBuild {
            externalNativeBuild {
            externalNativeBuild {
                cmake {
                cmake {
                cmake {
                    arguments += listOf("-DCMAKE_CXX_FLAGS_DEBUG=-Og", "-DCMAKE_C_FLAGS_DEBUG=-Og")
                    arguments += listOf("-DCMAKE_CXX_FLAGS_DEBUG=-Og", "-DCMAKE_C_FLAGS_DEBUG=-Og")
                    arguments += listOf("-DCMAKE_CXX_FLAGS_DEBUG=-Og", "-DCMAKE_C_FLAGS_DEBUG=-Og")
                }
                }
                }
            }
            }
            }
        }
        }
        }
        release {
        release {
        release {
            isMinifyEnabled = true
            isMinifyEnabled = true
            isMinifyEnabled = true
            isShrinkResources = true
            isShrinkResources = true
            isShrinkResources = true
            vcsInfo.include = false
            vcsInfo.include = false
            vcsInfo.include = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            externalNativeBuild {
            externalNativeBuild {
            externalNativeBuild {
                cmake {
                cmake {
                cmake {
                    arguments += "-DDEBUG_SYMBOLS_PATH=${layout.buildDirectory.get().asFile.absolutePath}/symbols"
                    arguments += "-DDEBUG_SYMBOLS_PATH=${layout.buildDirectory.get().asFile.absolutePath}/symbols"
                    arguments += "-DDEBUG_SYMBOLS_PATH=${layout.buildDirectory.get().asFile.absolutePath}/symbols"
                    arguments += "-DCMAKE_BUILD_TYPE=Release"
                    arguments += "-DCMAKE_BUILD_TYPE=Release"
                    arguments += "-DCMAKE_BUILD_TYPE=Release"



                    val releaseFlags = listOf(
                    val releaseFlags = listOf(
                    val releaseFlags = listOf(
                        "-flto",
                        "-flto",
                        "-flto",
                        "-ffunction-sections",
                        "-ffunction-sections",
                        "-ffunction-sections",
                        "-fdata-sections",
                        "-fdata-sections",
                        "-fdata-sections",
                        "-Wl,--gc-sections",
                        "-Wl,--gc-sections",
                        "-Wl,--gc-sections",
                        "-fno-unwind-tables",
                        "-fno-unwind-tables",
                        "-fno-unwind-tables",
                        "-fno-asynchronous-unwind-tables",
                        "-fno-asynchronous-unwind-tables",
                        "-fno-asynchronous-unwind-tables",
                        "-Wl,--exclude-libs,ALL",
                        "-Wl,--exclude-libs,ALL",
                        "-Wl,--exclude-libs,ALL",
                    )
                    )
                    )
                    val configFlags = listOf("-Oz", "-DNDEBUG").joinToString(" ")
                    val configFlags = listOf("-Oz", "-DNDEBUG").joinToString(" ")
                    val configFlags = listOf("-Oz", "-DNDEBUG").joinToString(" ")



                    cppFlags += releaseFlags
                    cppFlags += releaseFlags
                    cppFlags += releaseFlags
                    cFlags += releaseFlags
                    cFlags += releaseFlags
                    cFlags += releaseFlags



                    arguments += listOf(
                    arguments += listOf(
                    arguments += listOf(
                        "-DCMAKE_CXX_FLAGS_RELEASE=$configFlags",
                        "-DCMAKE_CXX_FLAGS_RELEASE=$configFlags",
                        "-DCMAKE_CXX_FLAGS_RELEASE=$configFlags",
                        "-DCMAKE_C_FLAGS_RELEASE=$configFlags",
                        "-DCMAKE_C_FLAGS_RELEASE=$configFlags",
                        "-DCMAKE_C_FLAGS_RELEASE=$configFlags",
                        "-DCMAKE_SHARED_LINKER_FLAGS=-Wl,--gc-sections -Wl,--exclude-libs,ALL -Wl,--icf=all -s -Wl,--hash-style=sysv -Wl,-z,norelro",
                        "-DCMAKE_SHARED_LINKER_FLAGS=-Wl,--gc-sections -Wl,--exclude-libs,ALL -Wl,--icf=all -s -Wl,--hash-style=sysv -Wl,-z,norelro",
                        "-DCMAKE_SHARED_LINKER_FLAGS=-Wl,--gc-sections -Wl,--exclude-libs,ALL -Wl,--icf=all -s -Wl,--hash-style=sysv -Wl,-z,norelro",
                    )
                    )
                    )
                }
                }
                }
            }
            }
            }
        }
        }
        }
    }
    }
    }



    buildFeatures {
    buildFeatures {
    buildFeatures {
        aidl = true
        aidl = true
        aidl = true
        buildConfig = true
        buildConfig = true
        buildConfig = true
        resValues = true
        resValues = true
        resValues = true
        compose = true
        compose = true
        compose = true
        prefab = true
        prefab = true
        prefab = true
    }
    }
    }



    packaging {
    packaging {
    packaging {
        jniLibs {
        jniLibs {
        jniLibs {
            useLegacyPackaging = true
            useLegacyPackaging = true
            useLegacyPackaging = true
        }
        }
        }
        resources {
        resources {
        resources {
            if (isReleaseTask) {
            if (isReleaseTask) {
            if (isReleaseTask) {
                // https://stackoverflow.com/a/58956288
                // https://stackoverflow.com/a/58956288
                // https://stackoverflow.com/a/58956288
                // It will break Layout Inspector, but it's unused for release build.
                // It will break Layout Inspector, but it's unused for release build.
                // It will break Layout Inspector, but it's unused for release build.
                excludes += "META-INF/*.version"
                excludes += "META-INF/*.version"
                excludes += "META-INF/*.version"
            }
            }
            }
            // https://github.com/Kotlin/kotlinx.coroutines?tab=readme-ov-file#avoiding-including-the-debug-infrastructure-in-the-resulting-apk
            // https://github.com/Kotlin/kotlinx.coroutines?tab=readme-ov-file#avoiding-including-the-debug-infrastructure-in-the-resulting-apk
            // https://github.com/Kotlin/kotlinx.coroutines?tab=readme-ov-file#avoiding-including-the-debug-infrastructure-in-the-resulting-apk
            excludes += "DebugProbesKt.bin"
            excludes += "DebugProbesKt.bin"
            excludes += "DebugProbesKt.bin"
            // https://issueantenna.com/repo/kotlin/kotlinx.coroutines/issues/3158
            // https://issueantenna.com/repo/kotlin/kotlinx.coroutines/issues/3158
            // https://issueantenna.com/repo/kotlin/kotlinx.coroutines/issues/3158
            excludes += "kotlin-tooling-metadata.json"
            excludes += "kotlin-tooling-metadata.json"
            excludes += "kotlin-tooling-metadata.json"
        }
        }
        }
    }
    }
    }



    externalNativeBuild {
    externalNativeBuild {
    externalNativeBuild {
        cmake {
        cmake {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            path = file("src/main/cpp/CMakeLists.txt")
            path = file("src/main/cpp/CMakeLists.txt")
        }
        }
        }
    }
    }
    }



    dependenciesInfo {
    dependenciesInfo {
    dependenciesInfo {
        includeInApk = false
        includeInApk = false
        includeInApk = false
        includeInBundle = false
        includeInBundle = false
        includeInBundle = false
    }
    }
    }



    androidResources {
    androidResources {
    androidResources {
        generateLocaleConfig = true
        generateLocaleConfig = true
        generateLocaleConfig = true
    }
    }
    }



    compileSdk {
    compileSdk {
    compileSdk {
        version = release(androidCompileSdkVersion) {
        version = release(androidCompileSdkVersion) {
        version = release(androidCompileSdkVersion) {
            minorApiLevel = androidCompileSdkMinorVersion
            minorApiLevel = androidCompileSdkMinorVersion
            minorApiLevel = androidCompileSdkMinorVersion
        }
        }
        }
    }
    }
    }
    ndkVersion = androidCompileNdkVersion
    ndkVersion = androidCompileNdkVersion
    ndkVersion = androidCompileNdkVersion
    buildToolsVersion = androidBuildToolsVersion
    buildToolsVersion = androidBuildToolsVersion
    buildToolsVersion = androidBuildToolsVersion



    defaultConfig {
    defaultConfig {
    defaultConfig {
        minSdk = androidMinSdkVersion
        minSdk = androidMinSdkVersion
        minSdk = androidMinSdkVersion
        targetSdk = androidTargetSdkVersion
        targetSdk = androidTargetSdkVersion
        targetSdk = androidTargetSdkVersion
        versionCode = managerVersionCode
        versionCode = managerVersionCode
        versionCode = managerVersionCode
        versionName = managerVersionName
        versionName = managerVersionName
        versionName = managerVersionName
        applicationId = managerPackageName
        applicationId = managerPackageName
        applicationId = managerPackageName



        val isPrBuild = rootProject.extra["isPrBuild"] as Boolean
        val isPrBuild = rootProject.extra["isPrBuild"] as Boolean
        val isPrBuild = rootProject.extra["isPrBuild"] as Boolean
        buildConfigField("boolean", "IS_PR_BUILD", isPrBuild.toString())
        buildConfigField("boolean", "IS_PR_BUILD", isPrBuild.toString())
        buildConfigField("boolean", "IS_PR_BUILD", isPrBuild.toString())
        resValue("string", "app_name", managerName)
        resValue("string", "app_name", managerName)
        resValue("string", "app_name", managerName)



        externalNativeBuild {
        externalNativeBuild {
        externalNativeBuild {
            cmake {
            cmake {
            cmake {
                arguments += "-DANDROID_STL=none"
                arguments += "-DANDROID_STL=none"
                arguments += "-DANDROID_STL=none"
                cFlags += baseCFlags + "-std=c2x"
                cFlags += baseCFlags + "-std=c2x"
                cFlags += baseCFlags + "-std=c2x"
                cppFlags += baseCppFlags + "-std=c++2b"
                cppFlags += baseCppFlags + "-std=c++2b"
                cppFlags += baseCppFlags + "-std=c++2b"
            }
            }
            }
        }
        }
        }



        ndk {
        ndk {
        ndk {
            abiFilters += listOf("arm64-v8a", "x86_64", "armeabi-v7a", "riscv64")
            abiFilters += listOf("arm64-v8a", "x86_64", "armeabi-v7a", "riscv64")
            abiFilters += listOf("arm64-v8a", "x86_64", "armeabi-v7a", "riscv64")
        }
        }
        }
    }
    }
    }



    splits {
    splits {
    splits {
        abi {
        abi {
        abi {
            isEnable = isReleaseTask
            isEnable = isReleaseTask
            isEnable = isReleaseTask
            reset()
            reset()
            reset()
            include("arm64-v8a", "x86_64", "armeabi-v7a", "riscv64")
            include("arm64-v8a", "x86_64", "armeabi-v7a", "riscv64")
            include("arm64-v8a", "x86_64", "armeabi-v7a", "riscv64")
            isUniversalApk = true
            isUniversalApk = true
            isUniversalApk = true
        }
        }
        }
    }
    }
    }



    lint {
    lint {
    lint {
        abortOnError = true
        abortOnError = true
        abortOnError = true
        checkReleaseBuilds = false
        checkReleaseBuilds = false
        checkReleaseBuilds = false
    }
    }
    }



    compileOptions {
    compileOptions {
    compileOptions {
        sourceCompatibility = androidSourceCompatibility
        sourceCompatibility = androidSourceCompatibility
        sourceCompatibility = androidSourceCompatibility
        targetCompatibility = androidTargetCompatibility
        targetCompatibility = androidTargetCompatibility
        targetCompatibility = androidTargetCompatibility
    }
    }
    }
}
}
}



baselineProfile {
baselineProfile {
baselineProfile {
    mergeIntoMain = true
    mergeIntoMain = true
    mergeIntoMain = true
    saveInSrc = true
    saveInSrc = true
    saveInSrc = true
    automaticGenerationDuringBuild = false
    automaticGenerationDuringBuild = false
    automaticGenerationDuringBuild = false
}
}
}



base {
base {
base {
    archivesName.set(
    archivesName.set(
    archivesName.set(
        "BakaSU_${managerVersionName}_$managerVersionCode",
        "ReBakaSU_${managerVersionName}_$managerVersionCode",
        "BakaSU_${managerVersionName}_$managerVersionCode",
    )
    )
    )
}
}
}



aboutLibraries {
aboutLibraries {
aboutLibraries {
    library {
    library {
    library {
        // Enable the duplication mode, allows to merge, or link dependencies which relate
        // Enable the duplication mode, allows to merge, or link dependencies which relate
        // Enable the duplication mode, allows to merge, or link dependencies which relate
        duplicationMode = com.mikepenz.aboutlibraries.plugin.DuplicateMode.MERGE
        duplicationMode = com.mikepenz.aboutlibraries.plugin.DuplicateMode.MERGE
        duplicationMode = com.mikepenz.aboutlibraries.plugin.DuplicateMode.MERGE
        // Configure the duplication rule, to match "duplicates" with
        // Configure the duplication rule, to match "duplicates" with
        // Configure the duplication rule, to match "duplicates" with
        duplicationRule = com.mikepenz.aboutlibraries.plugin.DuplicateRule.SIMPLE
        duplicationRule = com.mikepenz.aboutlibraries.plugin.DuplicateRule.SIMPLE
        duplicationRule = com.mikepenz.aboutlibraries.plugin.DuplicateRule.SIMPLE
    }
    }
    }
}
}
}



dependencies {
dependencies {
dependencies {
    lintChecks(project(":lint-rules"))
    lintChecks(project(":lint-rules"))
    lintChecks(project(":lint-rules"))
    baselineProfile(project(":baselineprofile"))
    baselineProfile(project(":baselineprofile"))
    baselineProfile(project(":baselineprofile"))



    implementation(platform(libs.koin.bom))
    implementation(platform(libs.koin.bom))
    implementation(platform(libs.koin.bom))
    implementation(libs.koin.core)
    implementation(libs.koin.core)
    implementation(libs.koin.core)
    implementation(libs.koin.android)
    implementation(libs.koin.android)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.compose.viewmodel)
    implementation(libs.koin.compose.viewmodel)
    implementation(libs.koin.compose.viewmodel)



    implementation(libs.gson)
    implementation(libs.gson)
    implementation(libs.gson)
    implementation(libs.commons.compress)
    implementation(libs.commons.compress)
    implementation(libs.commons.compress)
    implementation(libs.xz)
    implementation(libs.xz)
    implementation(libs.xz)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.profileinstaller)
    implementation(libs.androidx.profileinstaller)
    implementation(libs.androidx.profileinstaller)



    implementation(platform(libs.androidx.compose.bom))
    implementation(platform(libs.androidx.compose.bom))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.foundation)
    implementation(libs.androidx.foundation)
    implementation(libs.androidx.foundation)
    implementation(libs.androidx.documentfile)
    implementation(libs.androidx.documentfile)
    implementation(libs.androidx.documentfile)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.foundation)



    implementation(libs.androidx.compose.runtime.tracing)
    implementation(libs.androidx.compose.runtime.tracing)
    implementation(libs.androidx.compose.runtime.tracing)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.tooling)



    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)



    implementation(libs.miuix.blur)
    implementation(libs.miuix.blur)
    implementation(libs.miuix.blur)
    implementation(libs.miuix.material)
    implementation(libs.miuix.material)
    implementation(libs.miuix.material)
    implementation(libs.miuix.nav)
    implementation(libs.miuix.nav)
    implementation(libs.miuix.nav)



    implementation(libs.aboutlibraries.core)
    implementation(libs.aboutlibraries.core)
    implementation(libs.aboutlibraries.core)
    implementation(libs.aboutlibraries.compose.m3)
    implementation(libs.aboutlibraries.compose.m3)
    implementation(libs.aboutlibraries.compose.m3)



    implementation(libs.com.github.topjohnwu.libsu.core)
    implementation(libs.com.github.topjohnwu.libsu.core)
    implementation(libs.com.github.topjohnwu.libsu.core)
    implementation(libs.com.github.topjohnwu.libsu.service)
    implementation(libs.com.github.topjohnwu.libsu.service)
    implementation(libs.com.github.topjohnwu.libsu.service)
    implementation(libs.com.github.topjohnwu.libsu.io)
    implementation(libs.com.github.topjohnwu.libsu.io)
    implementation(libs.com.github.topjohnwu.libsu.io)



    implementation(libs.material.kolor)
    implementation(libs.material.kolor)
    implementation(libs.material.kolor)
    implementation(libs.monet.compat)
    implementation(libs.monet.compat)
    implementation(libs.monet.compat)
    implementation(libs.material.components)
    implementation(libs.material.components)
    implementation(libs.material.components)
    implementation(libs.androidx.palette.ktx)
    implementation(libs.androidx.palette.ktx)
    implementation(libs.androidx.palette.ktx)
    implementation(libs.capsule)
    implementation(libs.capsule)
    implementation(libs.capsule)



    implementation(libs.dev.rikka.rikkax.parcelablelist)
    implementation(libs.dev.rikka.rikkax.parcelablelist)
    implementation(libs.dev.rikka.rikkax.parcelablelist)



    implementation(libs.io.coil.kt.coil.compose)
    implementation(libs.io.coil.kt.coil.compose)
    implementation(libs.io.coil.kt.coil.compose)
    implementation(libs.ucrop)
    implementation(libs.ucrop)
    implementation(libs.ucrop)



    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.serialization.json)



    implementation(libs.me.zhanghai.android.appiconloader)
    implementation(libs.me.zhanghai.android.appiconloader)
    implementation(libs.me.zhanghai.android.appiconloader)
    implementation(libs.me.zhanghai.android.appiconloader.coil)
    implementation(libs.me.zhanghai.android.appiconloader.coil)
    implementation(libs.me.zhanghai.android.appiconloader.coil)
    implementation(libs.org.lsposed.hiddenapibypass)
    implementation(libs.org.lsposed.hiddenapibypass)
    implementation(libs.org.lsposed.hiddenapibypass)



    implementation(libs.markdown)
    implementation(libs.markdown)
    implementation(libs.markdown)
    implementation(libs.markwon.tables)
    implementation(libs.markwon.tables)
    implementation(libs.markwon.tables)
    implementation(libs.androidx.webkit)
    implementation(libs.androidx.webkit)
    implementation(libs.androidx.webkit)



    implementation(libs.lsposed.cxx)
    implementation(libs.lsposed.cxx)
    implementation(libs.lsposed.cxx)



    implementation(libs.accompanist.drawablepainter)
    implementation(libs.accompanist.drawablepainter)
    implementation(libs.accompanist.drawablepainter)
}
}
}
