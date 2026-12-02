# 构建升级说明

本次升级将项目从 Gradle 7.2 / AGP 7.1.2 / Kotlin 1.8.10 升级到 Gradle 9.9.3 / AGP 9.5.3 / Kotlin 2.4.21，构建脚本全部迁移为 Kotlin DSL，并使用 Version Catalog 统一管理依赖版本。

## 一、版本变化

| 项目 | 升级前 | 升级后 |
| --- | --- | --- |
| Gradle | 7.2 | 9.9.3 |
| Android Gradle Plugin | 7.1.2 | 9.5.3 |
| Kotlin | 1.8.10 | 2.4.21 |
| compileSdk / targetSdk | 33 | 36 |
| minSdk | 24 | 24（不变） |
| Java / JVM Target | 1.8 | 17 |
| 构建脚本 | Groovy DSL | Kotlin DSL（`.gradle.kts`） |
| 依赖管理 | 各模块硬编码 | Version Catalog（`gradle/libs.versions.toml`） |

### 依赖版本

| 依赖 | 升级前 | 升级后 |
| --- | --- | --- |
| androidx.appcompat:appcompat | 1.6.1 | 1.8.0 |
| androidx.constraintlayout:constraintlayout | 2.2.1 | 2.2.2 |
| androidx.activity:activity-ktx | 1.5.0 | 1.13.0 |
| androidx.lifecycle:lifecycle-viewmodel-savedstate | 2.6.2 | 2.11.1 |
| androidx.lifecycle:lifecycle-viewmodel-ktx | 2.6.2 | 2.11.1 |
| androidx.lifecycle:lifecycle-livedata-ktx | 2.6.2 | 2.11.1 |
| org.jetbrains.kotlinx:kotlinx-coroutines-core | 1.5.0 | 1.11.0 |
| junit:junit | 4.12 | 4.13.2 |
| androidx.test.ext:junit | -（旧 support 测试库） | 1.3.0 |
| androidx.test:runner | 1.0.2（support） | 1.7.0 |
| androidx.test.espresso:espresso-core | 3.0.2（support） | 3.7.0 |

## 二、文件变更

### 新增

| 文件 | 说明 |
| --- | --- |
| `settings.gradle.kts` | 使用 KTS 的工程配置，统一插件与依赖仓库 |
| `build.gradle.kts` | 根构建脚本，声明插件版本并 `apply false` |
| `app/build.gradle.kts` | app 模块 KTS 构建脚本 |
| `java/build.gradle.kts` | java 模块 KTS 构建脚本 |
| `gradle/libs.versions.toml` | Version Catalog，集中管理所有版本 |

### 删除

- `settings.gradle`
- `build.gradle`
- `app/build.gradle`
- `java/build.gradle`

### 修改

| 文件 | 说明 |
| --- | --- |
| `gradle/wrapper/gradle-wrapper.properties` | Gradle 版本改为 9.9.3 |
| `gradle/wrapper/gradle-wrapper.jar`、`gradlew`、`gradlew.bat` | Wrapper 重新生成 |
| `gradle.properties` | JVM 参数改为 `-Xmx2048m -Dfile.encoding=UTF-8` |
| `app/src/main/AndroidManifest.xml` | 移除 `package` 属性（AGP 8+ 必须使用 `namespace`） |
| `app/src/main/res/layout/activity_main.xml` | `android.support.constraint.ConstraintLayout` → `androidx.constraintlayout.widget.ConstraintLayout` |
| `app/src/main/res/layout/activity_second.xml` | 同上 |
| `app/src/androidTest/.../ExampleInstrumentedTest.kt` | 测试库从 `android.support.test.*` 迁移到 `androidx.test.*` |
| `.gitignore` | 忽略 Kotlin 2.x 生成的 `/.kotlin/` 目录 |
| `java/src/main/kotlin/...` 若干文件 | Kotlin 2.x 兼容修复：`toUpperCase()/toLowerCase()` → `uppercase()/lowercase()` |

## 三、关键迁移点

### 1. Version Catalog

所有依赖与插件版本集中在 `gradle/libs.versions.toml`：

```toml
[versions]
agp = "9.5.3"
kotlin = "2.4.21"
appcompat = "1.8.0"
# ...

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-jvm = { id = "org.jetbrains.kotlin.jvm", version.ref = "kotlin" }
```

模块中通过 `alias(libs.plugins.android.application)`、`libs.androidx.appcompat` 引用。后续升级只需修改 TOML 文件。

### 2. AGP 9 内置 Kotlin

AGP 9.0 起内置 Kotlin 支持并默认启用：

- **移除**了 `org.jetbrains.kotlin.android` 插件（重复应用会报错）
- `android.kotlinOptions {}` 已废弃，改用 `kotlin { compilerOptions {} }`
- 根工程声明 `kotlin.jvm 2.4.21`，内置 KGP 会自动对齐到 2.4.21（已验证 `kotlin-stdlib` 解析为 2.4.21）

### 3. AndroidX 迁移

原项目仍在使用已废弃的 support 库：

- 布局文件中的 ConstraintLayout 改为 AndroidX 全限定名
- Instrumented 测试改为 `androidx.test.runner.AndroidJUnitRunner`
- 移除 `com.android.support:constraint-layout`、support test runner/espresso

### 4. Kotlin 2.x 编译错误修复

Kotlin 2.x 将 `String.toUpperCase()` / `toLowerCase()` 的弃用级别提升为错误，已全部替换为 `uppercase()` / `lowercase()`。

### 5. Gradle 9 配置

- 仓库统一在 `settings.gradle.kts` 的 `pluginManagement` 与 `dependencyResolutionManagement` 中声明，并启用 `FAIL_ON_PROJECT_REPOS`
- 移除各模块内重复的 `repositories` / `buildscript` 块
- Gradle 9 要求 JDK 17 及以上（本项目使用 JDK 17）

## 四、验证命令

```bash
# 完整构建（app + androidTest + java 模块）
./gradlew clean assembleDebug assembleDebugAndroidTest :java:build

# app 单元测试
./gradlew :app:testDebugUnitTest
```

以上命令均构建成功，APK 输出于 `app/build/outputs/apk/debug/app-debug.apk`。

## 五、注意事项

1. **不要重新添加 `org.jetbrains.kotlin.android` 插件**：AGP 9 已内置 Kotlin，重复应用会导致构建失败。如需调整 Kotlin 版本，修改 TOML 中的 `kotlin` 版本即可。
2. **compileSdk 保持 36**：当前 SDK 与 build-tools 最高安装到 36，请勿直接改为 37，除非先安装对应平台与 build-tools。
3. **中文文件名与命令行构建**：`java` 模块包含大量中文文件名源码。在受限沙箱中执行命令行构建可能因路径编码报 `source file or directory not found`，在 Android Studio 或普通终端中构建不受影响。
4. **JDK 要求**：Gradle 9 需要 JDK 17+，请确认 `JAVA_HOME` 指向 JDK 17 或更高版本。
