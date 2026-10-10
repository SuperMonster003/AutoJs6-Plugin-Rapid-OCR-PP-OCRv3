/**
 * Rapid OCR (https://github.com/RapidAI/RapidOCR) build script (Kotlin DSL).
 *
 * Created by SuperMonster003 on Sep 19, 2024.
 * Transformed by SuperMonster003 on Sep 30, 2025.
 */

import groovy.json.JsonSlurper
import java.security.MessageDigest

plugins {
    id("org.autojs.build.utils")
    id("org.autojs.build.properties")
    id("org.autojs.build.jvm-convention")
    id("com.android.library")
    id("kotlin-parcelize")
}

ext {
    set("projectName", "Rapid OCR (PP-OCRv3 Mobile)")
}

val versionMap = mapOf(
    "OFFICIAL_NAME" to "1.3.0", /* From original build.gradle file. */
    "MIN_SDK" to props["MIN_SDK"].toInt(),
    "COMPILE_SDK" to props["COMPILE_SDK"].toInt(),
    "TARGET_SDK" to props["TARGET_SDK"].toInt(),
    "NDK" to props["RAPID_OCR/NDK"],
    "CMAKE" to props["RAPID_OCR/CMAKE"],
    "ONNX" to props["RAPID_OCR/ONNX"],
    "ONNX_RUNTIME" to props["RAPID_OCR/ONNX_RUNTIME"],
)

val nameMap = mapOf(
    "PROJECT" to extensions.extraProperties["projectName"] as String,
    "ONNX" to "Onnx",
    "ONNX_RUNTIME" to "Onnx Runtime",
    "NDK" to "NDK",
    "CMAKE" to "Cmake",
)

val libsToDeploy = listOf(
    utils.newLibDeployer(
        project,
        nameMap["ONNX"] as String,
        "https://github.com/RapidAI/RapidOcrOnnx/releases/download/${versionMap["ONNX"]}/Project_RapidOcrOnnx-${versionMap["ONNX"]}.7z",
    ).apply {
        setSourceDir("/Project_RapidOcrOnnx-${versionMap["ONNX"]}/models/")
        setDestDir("/src/main/assets/models/")
    },
)

utils.configureLibraryLifecycleHooks(
    project,
    nameMap["PROJECT"] as String,
    listOf("ONNX", "ONNX_RUNTIME", "NDK", "CMAKE")
        .map { "${nameMap[it] ?: it}: ${versionMap[it]}" },
    libsToDeploy,
    "isCleanupRapidOcr",
    listOf(".cxx"),
)

val onnxRuntimeNative by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
    isTransitive = false
}
dependencies {
    onnxRuntimeNative("com.microsoft.onnxruntime:onnxruntime-android:${versionMap["ONNX_RUNTIME"]}@aar")
}
val onnxRuntimeNativeDirectory = layout.buildDirectory.dir("onnxruntime-native")
val extractOnnxRuntimeNative by tasks.registering(Sync::class) {
    from({ zipTree(onnxRuntimeNative.singleFile) }) {
        include("headers/**", "jni/**/libonnxruntime.so")
    }
    into(onnxRuntimeNativeDirectory)
}
val openCvNative by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
    isTransitive = false
}
dependencies { openCvNative(files(rootProject.file("libs/opencv-native-4.8.0.aar"))) }
val openCvNativeDirectory = layout.buildDirectory.dir("opencv-native")
val extractOpenCvNative by tasks.registering(Sync::class) {
    from({ zipTree(openCvNative.singleFile) }) { include("headers/**", "jni/**") }
    into(openCvNativeDirectory)
}

// Provenance records pin the exact ONNX Runtime AAR and model assets validated on 4 KB and 16 KB devices.
// zh-CN: 来源记录固定了在 4 KB 与 16 KB 设备上验证过的 ONNX Runtime AAR 与模型资产.
val onnxRuntimeProvenanceFile = layout.projectDirectory.file("onnxruntime.provenance.json")
val modelsProvenanceFile = layout.projectDirectory.file("models.provenance.json")
val modelsDirectory = layout.projectDirectory.dir("src/main/assets/models")
val expectedOnnxRuntimeVersion = versionMap["ONNX_RUNTIME"] as String
val expectedModelsVersion = versionMap["ONNX"] as String
val verifyThirdPartyProvenance by tasks.registering {
    group = "verification"
    description = "Verifies the ONNX Runtime AAR and bundled models against the recorded SHA-256 provenance"
    val onnxRuntimeAar = onnxRuntimeNative
    val stamp = layout.buildDirectory.file("provenance/verified.txt")
    inputs.files(onnxRuntimeAar).withPropertyName("onnxRuntimeAar")
    inputs.files(onnxRuntimeProvenanceFile, modelsProvenanceFile).withPropertyName("provenance")
    inputs.files(fileTree(modelsDirectory)).withPropertyName("models")
    outputs.file(stamp)
    doLast {
        fun sha256(file: File): String {
            val digest = MessageDigest.getInstance("SHA-256")
            file.inputStream().use { input ->
                val buffer = ByteArray(1 shl 16)
                while (true) {
                    val read = input.read(buffer)
                    if (read < 0) break
                    digest.update(buffer, 0, read)
                }
            }
            return digest.digest().joinToString("") { "%02x".format(it.toInt() and 0xff) }
        }

        fun verify(label: String, file: File, bytes: Long, expectedSha256: String) {
            check(file.isFile) { "$label is missing: $file" }
            check(file.length() == bytes) { "$label size mismatch: expected=$bytes actual=${file.length()} ($file)" }
            val actual = sha256(file)
            check(actual.equals(expectedSha256, ignoreCase = true)) {
                "$label SHA-256 mismatch: expected=$expectedSha256 actual=$actual ($file)"
            }
        }

        val slurper = JsonSlurper()
        val onnxRuntime = slurper.parse(onnxRuntimeProvenanceFile.asFile) as Map<*, *>
        check(onnxRuntime["version"] == expectedOnnxRuntimeVersion) {
            "onnxruntime.provenance.json records ${onnxRuntime["version"]}, but RAPID_OCR_ONNX_RUNTIME_VERSION is $expectedOnnxRuntimeVersion"
        }
        val artifact = onnxRuntime["artifact"] as Map<*, *>
        verify("ONNX Runtime AAR", onnxRuntimeAar.singleFile, (artifact["bytes"] as Number).toLong(), artifact["sha256"] as String)

        val models = slurper.parse(modelsProvenanceFile.asFile) as Map<*, *>
        check(models["version"] == expectedModelsVersion) {
            "models.provenance.json records ${models["version"]}, but RAPID_OCR_ONNX_VERSION is $expectedModelsVersion"
        }
        val assets = models["assets"] as List<*>
        check(assets.isNotEmpty()) { "models.provenance.json lists no assets" }
        // Everything in the directory is packaged into APK assets, so unrecorded files are rejected.
        // zh-CN: 目录中的全部文件都会打包进 APK assets, 因此拒绝未记录的文件.
        val recorded = assets.map { (it as Map<*, *>)["file"] as String }.toSet()
        val present = modelsDirectory.asFile.listFiles()?.map { it.name }?.toSet().orEmpty()
        check(present == recorded) {
            "Model assets differ from models.provenance.json: unexpected=${(present - recorded).sorted()} missing=${(recorded - present).sorted()}"
        }
        assets.forEach { entry ->
            val asset = entry as Map<*, *>
            val name = asset["file"] as String
            verify("Model asset $name", modelsDirectory.file(name).asFile, (asset["bytes"] as Number).toLong(), asset["sha256"] as String)
        }

        stamp.get().asFile.apply {
            parentFile.mkdirs()
            writeText("onnxruntime=${artifact["sha256"]}\nmodels=${assets.size}\n")
        }
    }
}
extractOnnxRuntimeNative.configure { dependsOn(verifyThirdPartyProvenance) }

tasks.configureEach {
    if (name == "preBuild" || name.startsWith("configureCMake") || name.startsWith("buildCMake")) {
        dependsOn(verifyThirdPartyProvenance, extractOnnxRuntimeNative, extractOpenCvNative)
    }
}

android {

    namespace = "com.benjaminwan.ocrlibrary"
    version = versionMap["OFFICIAL_NAME"] as String

    ndkVersion = versionMap["NDK"] as String
    compileSdk = versionMap["COMPILE_SDK"] as Int

    defaultConfig {
        minSdk = versionMap["MIN_SDK"] as Int

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")

        externalNativeBuild {
            cmake {
                arguments += "-DOPENCV_NATIVE_DIR=${openCvNativeDirectory.get().asFile.invariantSeparatorsPath}"
                arguments += "-DONNXRUNTIME_NATIVE_DIR=${onnxRuntimeNativeDirectory.get().asFile.invariantSeparatorsPath}"
                arguments += "-DANDROID_STL=c++_shared"
                abiFilters += listOf("armeabi-v7a", "arm64-v8a", "x86_64", "x86")
            }
        }
    }

    lint {
        targetSdk = versionMap["TARGET_SDK"] as Int
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            version = versionMap["CMAKE"] as String
        }
    }
}

dependencies {
    implementation(fileTree(mapOf("include" to listOf("*.jar"), "dir" to "libs")))

    testImplementation(libs.junit)
    androidTestImplementation(libs.test.ext.junit)
    androidTestImplementation(libs.test.espresso.core)

    implementation(libs.core.ktx)
    implementation(libs.appcompat)
}
