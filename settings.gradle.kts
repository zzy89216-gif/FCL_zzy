pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
rootProject.name = "Fold Craft Launcher"
// 模块代码统一位于 code/ 目录（2026-12-04 仓库结构整理）：
// 项目名保持不变（:FCL 等），仅重定向 projectDir，任务名与跨模块依赖引用零影响
include(":FCL")
project(":FCL").projectDir = file("code/FCL")
include(":Terracotta")
project(":Terracotta").projectDir = file("code/Terracotta")
include(":ZipFileSystem")
project(":ZipFileSystem").projectDir = file("code/ZipFileSystem")
include(":LWJGL")
project(":LWJGL").projectDir = file("code/LWJGL")
// 子项目名以数字开头会导致 IntelliJ/Android Studio 无法正确解析模块依赖，
// 因此使用合法名称并重定向 projectDir（目录本身保持版本号命名）
include(":LWJGL:lwjgl-3.3.3")
project(":LWJGL:lwjgl-3.3.3").projectDir = file("code/LWJGL/3.3.3")
include(":LWJGL:lwjgl-3.4.1")
project(":LWJGL:lwjgl-3.4.1").projectDir = file("code/LWJGL/3.4.1")
