
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.STRING

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.buildkonfig)
}

// 根据本次 Gradle 请求的任务选择环境
val isProductionBuild = gradle.startParameter.taskNames.any { taskName ->
    taskName.contains("Production", ignoreCase = true) ||
        taskName.contains("Distribution", ignoreCase = true)
}

val buildKonfigFlavor = if (isProductionBuild) "release" else "dev"

extra["buildkonfig.flavor"] = buildKonfigFlavor

logger.lifecycle("BuildKonfig flavor: $buildKonfigFlavor")

buildkonfig {
    packageName = "com.example.myportfolio.config"

    // 基础配置
    defaultConfigs {
        buildConfigField(
            STRING,
            "BASE_URL",
            "https://myportfolio-api-f9c6.onrender.com"
        )
    }

    // 开发环境：本地前端连接本地后端
    defaultConfigs("dev") {
        buildConfigField(
            STRING,
            "BASE_URL",
            "http://localhost:8082"
        )
    }

    // 生产环境：连接生产后端
    defaultConfigs("release") {
        buildConfigField(
            STRING,
            "BASE_URL",
            "https://myportfolio-api-f9c6.onrender.com"
        )
    }
}

@OptIn(ExperimentalWasmDsl::class)
kotlin {
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(libs.material3)
            implementation(libs.material3.navigation.suite)
            implementation(compose.ui)

            // Navigation 3
            implementation(libs.navigation3.ui)

            // Material 3 Adaptive + Navigation 3
            implementation(libs.adaptive.navigation3)

            // Ktor Client
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json.mpp)

            implementation(libs.lifecycle.viewmodel.compose)
        }

        wasmJsMain.dependencies {
            implementation(libs.ktor.client.js)

            // Navigation 3 browser history integration
            implementation(libs.navigation3.browser)
        }
    }
}
