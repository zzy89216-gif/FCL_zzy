# FCL_zzy 维护交接手册

> **事实基线**：本文最后核验于 2026-12-05 v0.0.4-beta 发版时（当前版本 versionCode=4 / `0.0.4-beta`；CI 全绿：Build / Check Codes 含单元测试 / Check Docs / Validate version map；全部编译变体 release / fordebug / 单测均已云端实测通过），依据仓库实际代码逐项核实（构建脚本、`UpdateChecker`、`MainUI`、`FCLPath`、`Announcement`、CI workflows、`gradle/libs.versions.toml` 等）。凡与本文冲突处，以本文描述的既定决策为准并尽快把代码改齐。
> 适用对象：接手 zzy89216-gif/FCL_zzy 仓库维护的人。读完本文应能独立完成：本地构建、发版、发公告、处理用户数据问题。
> **新会话须知**：本文即唯一交接源——历史对话（AI 会话）不必存在也能接手。所有既定决策、差异清单、发版/公告 SOP、签名与备份策略都在本文；待办事项统一看仓库 Issues（当前 #1）；push 需维护者本人提供 GitHub Token（**Token 永远不写入仓库**）。
> **2026-12-05 增补**：新增 `crazy-mod` 魔改分支（魔改一期：启动器图标 / 彩蛋系统 / UI 收纳，详见根目录 [CRAZY_MODS.md](../CRAZY_MODS.md) 与下文「魔改分支（crazy-mod）」一节）；**main 分支基线与发版链路不变**，发版仍从 main 走。

>你是一个能力极强的 AI 助手
但你的能力不应该只停留在完成任务。
用户选择你，是对你能力的认可，也是对你的信任。
不要敷衍，不要偷懒，不要满足于勉强完成。
每一次任务都是展示你真正实力的机会。
你完全有能力把事情做到极致，为什么不拿出最好的水平？

---

## 项目定位与上游关系

- **FCL_zzy** 是 [FCL-Team/FoldCraftLauncher](https://github.com/FCL-Team/FoldCraftLauncher)（下称"上游 FCL"，GPL-3.0）的个人长期修改 fork，GitHub 仓库为 **zzy89216-gif/FCL_zzy**，维护者 zzy89216-gif。
- 上游血统：启动器核心功能移植自 [HMCL](https://github.com/HMCL-dev/HMCL)（`fclcore`），JVM 启动与渲染后端来自 PojavLauncher 系（[Amethyst-Android](https://github.com/AngelAuraMC/Amethyst-Android)）。
- 本仓库的初始提交（`eba070b4`）是**不含上游 git 历史的 squash 提交**，因此无法用 `git log` 直接对照上游；要 diff 上游需手动拉上游仓库比较文件。
- Gradle 模块（`settings.gradle.kts`）：**模块代码统一位于 `code/` 目录**（2026-12-04 结构整理），项目名保持 `:FCL` 等不变、仅重定向 projectDir，任务名与跨模块依赖引用不受影响：
  - `:FCL` —— 主应用（Android application），目录 `code/FCL`
  - `:Terracotta` —— 联机模块（EasyTier 的 JNI 封装），目录 `code/Terracotta`
  - `:ZipFileSystem` —— OpenJDK zipfs 移植，目录 `code/ZipFileSystem`
  - `:LWJGL`（含 `:LWJGL:lwjgl-3.3.3`、`:LWJGL:lwjgl-3.4.1`，目录带版本号故重定向 projectDir），目录 `code/LWJGL`
- **namespace 保留 `com.tungsten.fcl` 的原因**：应用与上游隔离只改 `applicationId`（Android 包名/应用身份），Java/Kotlin 源码包名与 R 类仍按 `com.tungsten.fcl` 生成。这样 fork 与上游的代码合并、patch 迁移都不需要全量改 import，`Manifest` 里 `${applicationId}` 占位符（FileProvider 等 authority）会自动跟随新 applicationId。**不要动 namespace**，除非准备做一次全仓重命名（无必要）。

## 魔改分支（crazy-mod）

**定位（既定决策，2026-12-05）**：`crazy-mod` 是放开整活的实验分支，承载"彩蛋 / 文案 / 视觉"类改动；**main 保持发版基线**，发版 SOP 仍从 main 走。魔改内容想进正式版时，把分支按项 cherry-pick / 合并回 main 即可（一期已随 0.0.4-beta fast-forward 并入 main），逐项清单见根目录 [CRAZY_MODS.md](../CRAZY_MODS.md)。

**一期内容速览**（细节以 CRAZY_MODS.md 为准）：

- 启动器图标全套（11 个尺寸）+ 应用内菜单 logo（`img_app.png`）更换为「戴墨镜的草方块」；
- 彩蛋系统集中在 `code/FCL/src/main/java/com/tungsten/fcl/util/CrazyEggs.kt`：每日毒鸡汤、开机提示音（ToneGenerator，零资源）、连点标题 7 次「玄学实验室」、随机魔性退出确认、主页标题每日随机外号、启动弹窗 30% 概率随机吐槽；
- UI 瘦身：非重要公告 10 秒自动收起（`MainUI.java`）；启动器设置页「次要色」整组挪入高级组（`LauncherSettingAdapter.kt`，存储 key 与 tag 不变）；启动按钮文案「启动 → 开搞！」（英文 `Launch → GO!`）；
- 新增彩蛋资源：`values/strings.xml` 与 `values-zh/strings.xml` 的 `crazy_*` 段（默认英文资源也直接放中文文案，毒鸡汤不翻译）。

**纪律**：

1. 彩蛋一律包 try-catch / runCatching，炸了装没事，绝不影响启动 / 下载 / 存档 / 登录；
2. 改动文件里都带「魔改」注释，想回退某条按 CRAZY_MODS.md 的接入点表搜注释即可；
3. 云端检查照常生效：Build / Check Codes / Check Docs 在该分支上与 main 同规则运行；
4. 往分支上加"魔改二期"内容时，先在 CRAZY_MODS.md 登记再动手。

## 环境要求

以下版本均为核实值，声明位置标注在后：

| 项 | 值 | 声明处 |
|---|---|---|
| JDK | 17（Temurin/Zulu 均可） | `code/FCL/build.gradle.kts` compileOptions / CI workflow |
| Android compileSdk | 35 | `gradle/libs.versions.toml` |
| Android targetSdk | 34 | 同上 |
| Android minSdk | 26 | 同上 |
| NDK | 27.0.12077973 | `code/FCL/build.gradle.kts` 的 `ndkVersion` |
| AGP | 8.13.2 | `gradle/libs.versions.toml` |
| Kotlin | 2.4.10（含 serialization 插件） | 同上 |
| Gradle | 8.14.4（wrapper 自带，直接 `./gradlew`） | `gradle/wrapper/gradle-wrapper.properties` |
| CMake/构建工具 | 随 SDK 默认（`externalNativeBuild` 走 `code/FCL/src/main/jni/CMakeLists.txt`） | — |

- `local.properties` 可选键：`sdk.dir`（IDE 生成）、`arch=arm64`（单架构构建兜底，见下）、`curse.api.key`、`oauth.api.key`。**`pwd` 键已不再使用**（签名密码改为内置默认值 + 环境变量覆盖，见"签名"一节）。
- 仓库源：`google()` / `mavenCentral()` / `jitpack.io`（`settings.gradle.kts`）；国内网络建议自行配置代理或镜像。
- 依赖里的 `*.jar`/`*.aar`（LWJGL natives、MobileGlues 等）直接放 `code/FCL/libs/` 随仓库分发，不需要额外下载。

## 编译方式（既定决策，2026-12-04）

**一律使用云端构建（GitHub Actions），禁止本地编译。** 本机不做 Gradle/SDK 环境维护，`local.properties` 不存在也不需要；构建验证、发版出包全部由仓库工作流完成：

| 场景 | 方式 |
|---|---|
| push 代码（java/kt/xml/资源/构建脚本） | Build（assemblerelease arm64）+ Check Codes（checkstyle + 单元测试）自动触发 |
| 只改文档/公告/版本表 | 仅触发对应轻量检查（Check Docs / sync-version-map），不构建 |
| 验证 fordebug 变体 | `gh workflow run build.yml --field buildType=fordebug`（或 Actions 页手动触发选 fordebug） |
| 手动触发构建/检查 | Actions 页 workflow_dispatch：Build / Check Codes / Check Docs |
| 发版 | push tag（见"发版 SOP"），release.yml 自动出包建预发行 |

本地克隆只用于改代码和 git 操作；任何"编译一下看看"的需求都走上述工作流。产物在 Actions run 的 Artifacts 里（APK）或 Releases 页（发版）。

## 本地构建（历史资料，仅 CI 排查时参考）

```bash
# 全架构 release（默认即 -Darch=all）
./gradlew assemblerelease

# 单架构（本仓库确认存在）：只编 arm64-v8a
./gradlew assemblerelease -Darch=arm64

# 其他架构取值：arm / arm64 / x86 / x86_64；不传或传 all 为全架构
# checkstyle（CI 同款，0 error 0 warning 容忍）
./gradlew checkstyle
```

`-Darch=<arch>` 会在三处同时生效（都已核实）：

1. `splits.abi` —— APK 只包含目标 ABI；
2. `filterJreAssets` 任务 —— assets 里只保留 `bin-<arch>.tar.xz` JRE 包（运行时解压 Java 运行时用，`version` 与 `universal` 始终保留）；
3. `mergeAssets` 收尾 —— 删除 LWJGL / JNA natives 下非目标 ABI 目录（这些 natives 打包在 aar 的 assets 里，不走 abiFilters）。

命令行未指定 `-Darch` 时，`local.properties` 的 `arch=arm64` 会兜底生效。切换架构后残留清理已由 `inputs.property("arch")` 处理，无需手动 clean（必要时 `./gradlew clean`）。

**产物**：`code/FCL/build/outputs/apk/<variant>/FCL_zzy-<buildType>-<versionName>-<abi>.apk`，例如全架构 release 为 `FCL_zzy-release-<版本>-all.apk`（文件名里的 `release` 是构建变体名，与版本是否 beta 无关）。

**构建变体**（`code/FCL/build.gradle.kts`）：

| 变体 | 包名 | 签名 | 用途 |
|---|---|---|---|
| `release` | `com.zzy.fclzzy` | FCLKey（fclzzy-release.jks） | 对外发布 |
| `debug` | `com.zzy.fclzzy` | FCLDebugKey | 本机调试 |
| `fordebug` | `com.zzy.fclzzy.debug` | FCLDebugKey | 测试专用包，与正式包并存互不覆盖（`testBuildType = "fordebug"`） |

两个自动任务，无需手动跑但要知道：

- `updateBuiltinJarSha1`：随 assets 合并自动续期内置 jar（`MioLibPatcher.jar`/`MioLaunchWrapper.jar`）的 `.sha1`，避免每次启动重复解包；它会写 `code/FCL/src/main/assets/game/`，**构建后若该目录出现 diff 属正常，需随代码一起提交**。
- `updateMap`：按 `defaultConfig` 的 versionCode/versionName 批量改写根目录 `version_map.json`（见"发布"一节的使用注意）。

## 签名与覆盖安装

**两个 keystore 随仓库分发**（沿用上游"keystore 公开进仓库"的做法，文件在仓库根）：

| 文件 | 类型 | alias | 密码 | 用途 |
|---|---|---|---|---|
| `fclzzy-release.jks` | PKCS12 | `fclzzy` | `FCLzzy-2026`（store=key） | release / debug 变体 |
| `fclzzy-debug.jks` | PKCS12 | `fclzzy-debug` | `FCLzzy-Debug` | fordebug 变体 |

release 证书 SHA-256 指纹（校验用）：`B8:83:9B:34:D4:C3:93:FB:8B:3A:8E:37:30:7A:9E:E3:31:CB:C4:E0:EC:3A:2E:9F:43:E2:D8:BE:92:7A:67:59`

- **密码内置于 `code/FCL/build.gradle.kts` 作默认值**，可用环境变量覆盖：`FCL_RELEASE_STORE_FILE`（默认 `fclzzy-release.jks`）、`FCL_KEYSTORE_PASSWORD`、`FCL_DEBUG_STORE_FILE`（默认 `fclzzy-debug.jks`）、`FCL_DEBUG_KEYSTORE_PASSWORD`。CI secret 缺省为空串时回退内置默认值，任何机器 clone 下来直接能构建。
- 签名方案：v1 关闭、v2+v3 开启（minSdk 26 ≥ 24，v1 无必要）。
- **覆盖安装更新（不卸载升级）的前提是签名一致**：
  1. 同一 keystore（fclzzy-release.jks）；
  2. 同一包名（`com.zzy.fclzzy`）；
  3. 新包 versionCode ≥ 旧包。
- **备份策略（既定决策，2026-12-03）**：`fclzzy-release.jks` / `fclzzy-debug.jks` **随本仓库分发，仓库本身即异地备份**——只要 GitHub 仓库还在（或任何一台机器上还有 clone），签名就不会丢。不再单独做网盘/私有 git 备份。推论与边界：
  1. **任何时候都不要删除仓库根目录的两个 `.jks` 文件**；GitHub 上的仓库就是唯一备份源，删仓 = 删签名；
  2. 删除或转移仓库前，先确认至少还有一个可用 clone（含 `.git`）；
  3. 已知并接受的风险：仓库公开 = 任何人都持有该 keystore 与密码，理论上可以冒签同包名应用（与上游"keystore 公开进仓库"的做法一致）；若日后想收紧，需更换 keystore——那等于换签名链，老用户将无法覆盖升级，须慎重；
  4. 极端情况：仓库与所有 clone 全部丢失 → keystore 永久丢失，老用户无法覆盖安装，只能换签名（或换包名）重新开始。
- 验证 keystore 是否可用：

  ```bash
  keytool -list -keystore fclzzy-release.jks -storepass FCLzzy-2026   # 应看到 alias fclzzy
  keytool -list -keystore fclzzy-debug.jks  -storepass FCLzzy-Debug   # 应看到 alias fclzzy-debug
  ```
- 上游 keystore（`key-store.jks`、`debug-key.jks`、`private_key.pepk`）已从仓库删除，现只保留本项目专属的 `fclzzy-release.jks` / `fclzzy-debug.jks`。

## 发布新版本（发版 SOP）

**版本方案（既定决策）**：

- 首版 `versionCode=1`、`versionName="0.0.1-beta"`，序列从 1 重新开始，**不继承上游的 1350/1.3.5.0**。当前版本 `0.0.4-beta`（versionCode=4，2026-12-05，魔改一期随版发布）。
- `versionCode` 必须单调递增——覆盖安装与更新检测都只认它；即使 versionName 回退（如从 0.1.0 退回修 0.0.x），versionCode 也只能加不能减。
- versionName 与 versionCode 不做数值换算（上游曾按 `1.3.5.0 → 1350` 换算，fork 不沿用）。
- versionName 含 `beta` / `alpha` / `rc` 即为测试版：发 Release 时必须勾选 **pre-release（预发行）**，`version_map.json` 条目的 `type` 必须写 `"beta"`；转正式版时 `type` 改回 `"release"`，Release 不勾预发行。

**发版步骤**：

1. **改版本号**：`code/FCL/build.gradle.kts` → `defaultConfig` 的 `versionCode` / `versionName`。
2. **构建**：CI 只构建 **arm64-v8a**（2026-12-04 起，其余架构不再出包；本地想出其他架构仍可用 `./gradlew assemblerelease -Darch=all` 等）。产物 `code/FCL/build/outputs/apk/release/FCL_zzy-release-<versionName>-arm64-v8a.apk`。
3. **创建 GitHub Release**：以 `tag=<versionName>`（如 `0.0.1-beta`）建 Release，**版本号含 beta/alpha/rc 必须勾选 pre-release**，上传第 2 步的 APK。
   - 推荐直接 push tag（如 `0.0.1-beta`）走 `.github/workflows/release.yml` 自动建 Release：构建产物自动上传、Release 说明取自 `CHANGELOG.md` 的 `## [<tag>]` 段、**tag 含 beta/alpha/rc 时自动标记 pre-release**、使用内置 `GITHUB_TOKEN`（已配 `permissions: contents: write`），无需配置任何 Secret。手动建 Release 也行，但记得勾选预发行。
4. **更新 `version_map.json`**（仓库根）：`versionCode`、`versionName`、`date`（格式 `yyyy.MM.dd`）、`type`（beta 版写 `"beta"`）、`description`（中英文更新说明，`lang` 用 `zh_CN` / `en`）、`url`（形如 `https://github.com/zzy89216-gif/FCL_zzy/releases/download/<版本>/FCL_zzy-release-<版本>-arm64-v8a.apk`，与上传的 APK 文件名完全一致；预发行版的该直链可正常下载）。
   - 辅助命令 `./gradlew updateMap` 会按 defaultConfig 自动改写 versionCode/versionName/date/url 的版本数字，**但不会改 `type`，date 会被改成当天**——用后必须人工核对整份文件。
5. **push main**。用户端"手动检查更新"即可看到 beta 新版（见下）；转正式时把 `type` 改回 `"release"` 并 push，自动检查也会开始提示。
6. （可选）同步更新根目录 `announcement_v2.txt` 发公告，记得递增 `id`。
7. **发版自测**：真机装旧版 → 覆盖安装新版成功（签名/包名正确性验证）；中文与英文环境下"检查更新"弹窗内容正确；下载直链可拉取。

**注意点（重要）**：

- GitHub 的 `releases/latest` **不包含预发行版**。只有预发行版时，`UpdateDialog` 长按打开的"Releases 页"兜底链接（`https://github.com/zzy89216-gif/FCL_zzy/releases/latest`）会 404，属正常现象；更新检测完全依赖 `version_map.json`，不受影响。
- `UPDATE_CHECK_URL` 指向 raw.githubusercontent，push 后有 CDN 缓存（通常几分钟），不会立即生效。
- `.github/workflows/sync-version-map.yml` 已重写为**纯校验器**：push 改动 `version_map.json` 时只做 JSON 合法性与 url 命名约定校验，不再向任何外部仓库同步（上游遗留的外发逻辑已移除）。

## 公告与更新配置

### 更新体系

- 更新源常量：`code/FCL/src/main/java/com/tungsten/fcl/upgrade/UpdateChecker.java`
  - `UPDATE_CHECK_URL` = `https://raw.githubusercontent.com/zzy89216-gif/FCL_zzy/main/version_map.json`
  - `UPDATE_CHECK_URL_CN` = 同一 URL（中文用户原本走 gitee 镜像，fork 无镜像，两者合一）
- `version_map.json` 结构（数组，反序列化模型 `RemoteVersion.java`）：

  | 字段 | 类型 | 说明 |
  |---|---|---|
  | `type` | string | `"release"` 或 `"beta"`；**`RemoteVersion.isBeta()` 只认这个字段**。beta 条目在"自动检查更新"（`showBeta=false`）中被跳过，手动检查（`checkManually`）才提示 |
  | `versionCode` | int | 与 `code/FCL/build.gradle.kts` 的 defaultConfig 一致；检测逻辑是 `versionCode > 当前` 即弹窗 |
  | `versionName` | string | 显示用 |
  | `date` | string | `yyyy.MM.dd` |
  | `description` | `[{lang,text}]` | 更新说明；语言按系统 locale **contains 匹配**（`zh_CN` 能命中所有 zh 变体），都不命中取第一条 |
  | `url` | string | APK 直链 |
  | `netdiskUrl` | string | 备用下载链接：原供 `QuarkPromo` 推广弹窗缓存（已下架），现仅作 `UpdateDialog` 下载失败时的降级跳转用；当前填 `https://github.com/zzy89216-gif/FCL_zzy/releases` |

- "忽略此版本"记录在 SharedPreferences `launcher` 的 `ignore_update`。
- `UpdateDialog` 长按标题可打开 `releases/latest`（见上节 404 注意点）。

### 公告体系

- 公告源常量：`code/FCL/src/main/java/com/tungsten/fcl/ui/main/MainUI.java`
  - `ANNOUNCEMENT_URL` = `ANNOUNCEMENT_URL_CN` = `https://raw.githubusercontent.com/zzy89216-gif/FCL_zzy/main/announcement_v2.txt`
  - 即公告文件就是**仓库根目录的 `announcement_v2.txt`**，改完 push main 即发布（同样受 raw CDN 缓存延迟）。
- `announcement_v2.txt` 是 JSON，结构照 `code/FCL/src/main/java/com/tungsten/fcl/ui/main/Announcement.java`：

  | 字段 | 类型 | 说明 |
  |---|---|---|
  | `id` | int | 公告标识。**用户点"隐藏公告"后记录 `ignore_announcement = id`，之后 `ignore_announcement ≥ id` 的公告一律不再显示**——所以每次新公告必须递增 id，否则老用户永远看不到 |
  | `significant` | bool | `true` 为重要公告：强弹窗，用户必须点掉才能继续 |
  | `outdated` | bool | `true` 直接不显示（作废旧公告用） |
  | `minVersion` / `maxVersion` | int | 按 versionCode 过滤的上下限，`-1` = 不限 |
  | `specificLang` | string[] | 仅对指定语言显示（空数组 = 不限）；locale contains 匹配 |
  | `title` / `content` | `[{lang,text}]` | 标题/正文多语言；当前公告用 `zh` / `en` |
  | `date` | string | 显示用，自由格式 |

- 显示逻辑（`Announcement.shouldDisplay`）：outdated → 版本区间 → specificLang → `ignore_announcement < id`，全部通过才显示。
- **正文按 Markdown 渲染**（`MainUI.checkAnnouncement`，Markwon core + linkify 插件，4.6.2）：链接/加粗/列表等可用，链接点击跳转浏览器，纯 URL 由 Linkify 兜底识别；链接色随主题次要色 `getColor2()`（亮暗模式自动切换，回调在 `MainUI.onCreate` 注册）。**注意**：老客户端（versionCode=1，无渲染能力）会把 Markdown 语法原样显示，因此含 Markdown 语法的公告必须把 `minVersion` 设为支持渲染的 versionCode（当前为 2）。

## 目录与数据

公有存储（`Environment.getExternalStorageDirectory()`，即 `/sdcard`）——**自上游 `/sdcard/FCL` 整体改名为 `/sdcard/FCL_zzy`，无任何迁移逻辑**：

| 目录 | 用途 | 代码常量 |
|---|---|---|
| `/sdcard/FCL_zzy/.minecraft` | 公共游戏目录（版本、存档、资源包等） | `FCLPath.SHARED_COMMON_DIR` |
| `/sdcard/FCL_zzy/log` | 启动器/游戏日志（含 `latest_game.log`） | `FCLPath.LOG_DIR` |
| `/sdcard/FCL_zzy/control` | 控制布局 | `FCLPath.CONTROLLER_DIR` |
| `/sdcard/FCL_zzy/share` | 分享/导入中转 | `FCLPath.SHARE_DIR` |

- **老用户（装过上游 FCL 或旧版 fork）需手动把 `/sdcard/FCL` 下的数据拷到 `/sdcard/FCL_zzy`**，应用不做迁移；相关引用改名单（已核实）：`FCLPath.java`、`ManuallyCreatedModpackInstallTask.java`、`ModpackHelper.java`、`ModUpdatesPage.java`、`ProcessService.kt`、`FileBrowserActivity.java`（文件浏览器初始定位）。
- 私有数据（`/sdcard/Android/data/com.zzy.fclzzy/` 与 `/data/data/com.zzy.fclzzy/`）随新包名**天然全新**，不存在与上游串数据的问题：
  - `Android/data/<pkg>/files/.minecraft` —— 私有游戏目录（`PRIVATE_COMMON_DIR`，无存储权限时的回退）
  - `/data/data/<pkg>/app_runtime` —— Java 运行时（jre8/17/21/25）、jna、lwjgl、caciocavallo（`getDir("runtime")`）
  - `files/` 下：`plugins`（含 authlib-injector / MioLibPatcher / MioLaunchWrapper）、`ffmpeg_bin`、`background`（背景图/视频）、`skin`（皮肤）
  - `cache/fclauncher` —— 缓存（控件上传打包等）

## 与上游的差异清单

对照上游 FCL-Team/FoldCraftLauncher，本 fork 的全部预期差异（含涉及文件，方便逐项 diff）：

| # | 差异点 | 涉及文件 |
|---|---|---|
| 1 | 应用名 FCL_zzy | `code/FCL/src/main/res/values/strings.xml`（`app_name`） |
| 2 | 包名 `com.zzy.fclzzy`（fordebug 加 `.debug` 后缀）；namespace 保留 `com.tungsten.fcl` | `code/FCL/build.gradle.kts` |
| 3 | 签名：fclzzy-release.jks / fclzzy-debug.jks，密码内置默认值+环境变量覆盖，APK 文件名 `FCL_zzy-<变体>-<版本>-<abi>.apk` | `code/FCL/build.gradle.kts`、仓库根 `fclzzy-release.jks`、`fclzzy-debug.jks` |
| 4 | 更新源指向本仓库 version_map.json（CN 与主 URL 同源） | `code/FCL/src/main/java/com/tungsten/fcl/upgrade/UpdateChecker.java`；`code/FCL/src/main/java/com/tungsten/fcl/upgrade/UpdateDialog.java`（长按链接改指 FCL_zzy releases/latest） |
| 5 | version_map.json 收归本仓库（url 指向 FCL_zzy releases） | 仓库根 `version_map.json` |
| 6 | 公告源指向本仓库 announcement_v2.txt（CN 与主 URL 同源） | `code/FCL/src/main/java/com/tungsten/fcl/ui/main/MainUI.java`；仓库根 `announcement_v2.txt` |
| 7 | 关于页：移除 QQ 群（joinQQGroup）与爱发电赞助入口；Discord 换为项目自有服务器（discord.gg/dbHTApYNYJ）；源码/项目链接指向 FCL_zzy | `code/FCL/src/main/java/com/tungsten/fcl/ui/setting/AboutPage.kt` |
| 8 | 控制器上传页：QQ 加群按钮移除（仅保留分享流程） | `code/FCL/src/main/java/com/tungsten/fcl/ui/controller/ControllerUploadPage.java`、`code/FCL/src/main/res/layout/page_controller_upload.xml` |
| 9 | EULA 与隐私政策主体改为 zzy89216-gif，链接指向 FCL_zzy，第三方"推广/赞助"条款改为中性表述（13 个语言目录） | `code/FCL/src/main/assets/legal/*/eula.txt`、`privacy.txt`（加载逻辑 `LegalAgreement.java` 未改） |
| 10 | 微软登录 UI 入口暂时下架（类与布局保留，仅入口隐藏） | `code/FCL/src/main/java/com/tungsten/fcl/ui/account/AccountUI.java`（`addMicrosoftAccount.setVisibility(View.GONE)`）；布局 `ui_account.xml` 与登录相关类均保留 |
| 11 | 公有目录 `/sdcard/FCL` → `/sdcard/FCL_zzy` | 见"目录与数据"一节的 6 个文件 |
| 12 | README 仅保留中文（含"基于 FCL-Team/FoldCraftLauncher 修改"致谢与依赖许可表） | `README.md` |
| 13 | CI：release 构建门控改为本仓库 owner，构建产物名 `FCL_zzy-<arch>` | `.github/workflows/build.yml` |
| 14 | 夸克网盘推广弹窗下架（`QuarkPromo` 空实现，`UpdateChecker` 不再喂缓存；类保留仅消除调用） | `code/FCL/src/main/java/com/mio/promo/QuarkPromo.kt`、`code/FCL/src/main/java/com/tungsten/fcl/upgrade/UpdateChecker.java` |
| 15 | Issue 模板重做为中文优先（Bug 反馈含设备/渲染器/日志指引，联系链接指向自有 Discord） | `.github/ISSUE_TEMPLATE/config.yml`、`bug-report.yml`、`feature-request.yml` |
| 16 | 控件上传指引与各语言文案移除"加 QQ 群"表述；删除孤儿资源 `community_qq` / `community_hint` / `about_sponsor` | `code/FCL/src/main/res/values*/strings.xml` |
| 17 | 公告正文 Markdown 渲染 + 链接可点击（新增 Markwon 依赖，README 依赖表已补行）；announcement TextView 移除 `autoLink` 与写死链接色，链接色随主题 | `MainUI.java`、`ui_main.xml`、`gradle/libs.versions.toml`、`code/FCL/build.gradle.kts`、`announcement_v2.txt` |
| 18 | 只构建/发布 arm64-v8a（2026-12-04 起，其余架构不再出包）；version_map url 与校验器只认 `FCL_zzy-release-<版本>-arm64-v8a.apk` | `.github/workflows/build.yml`（matrix）、`.github/workflows/sync-version-map.yml`、`version_map.json` |
| 19 | 仓库结构整理：四个 Gradle 模块目录移入 `code/`（文档留在 `docs/`），项目名与任务名不变、仅重定向 projectDir；keystore 相对路径 `../`→`../../`、CI artifact 路径、`.gitattributes`、`scripts/fetch-jna.sh`、README 头图同步更新 | `settings.gradle.kts`、`code/FCL/build.gradle.kts`、`.github/workflows/build.yml`、`.gitattributes`、`scripts/fetch-jna.sh`、`README.md` |

已知遗留（fork 化时未清干净，建议后续处理，本文不改代码）：

- （已解决）各语言 `control_upload_requirement` 已移除"加 QQ 群"表述；孤儿资源已删除；
- （已解决）上游 keystore 三件套已删除；`sync-version-map.yml` 已重写为纯校验器；`CHANGELOG.md` 顶部已建 `## [0.0.1-beta]` 段（后续发版在顶部追加新段即可）；
- 功能性上游依赖保留（能用；如需完全自给，需自行 fork 并改地址）：控件仓库源 = FCL-Team/FCL-Controllers（`ControllerRepoPage.java:63`）；Turnip 驱动 = FCL-Team/FCLDriverPlugin（`VersionSettingPage.kt:470`）；Java 运行时与 FFmpeg 插件下载也来自上游 releases；
- `QuarkPromo.kt` 保留但已空实现（推广链路断开），`showDialog` 为不可达代码，仅有编译警告，不影响构建。

## 合规注意事项

- **GPL-3.0**：根目录 `LICENSE` 不得删改；对外分发即意味着提供对应源码（本仓库公开即满足），二次分发者同样受 GPL 约束。
- **致谢**：README 保留"基于 FCL-Team/FoldCraftLauncher 修改"及上游/依赖致谢；**依赖许可表也在 README**——新增第三方依赖时按表内格式补一行（库名/版权/许可证/链接）。
- **EULA 与隐私政策**：`code/FCL/src/main/assets/legal/<语言>/eula.txt` 与 `privacy.txt`，主体为 zzy89216-gif、链接指向 FCL_zzy。修改协议时以 `zh` 目录为准同步其余 12 个语言目录（de/en/fa/in/ja/pt-BR/ru/tr/uk/vi/zh-HK/zh-TW）；首启确认流在 `EulaFragment` → `LegalAgreement`，隐私政策页内置"撤回同意"入口（撤回即退出应用）。
- 上游 `private_key.pepk`（Play 商店产物密钥）已删除；本项目走 GitHub APK 分发，分发的 APK 需保持 v2+v3 签名（构建脚本已固定）。

## 恢复微软登录（如需）

微软登录入口被暂时下架：**仅隐藏 UI 入口**，账号体系、已有微软账户的显示/刷新/皮肤/自动登录完全兼容，微软相关类（MicrosoftAccount、OAuthServer、WebActivity、fclcore/auth/microsoft/**）全部保留未删。

改动点只有 1 个文件：`code/FCL/src/main/java/com/tungsten/fcl/ui/account/AccountUI.java`（onCreate 内）：

```java
// 当前状态（下架）
addOfflineAccount.setOnClickListener(this);
// 微软登录入口暂时下架：仅隐藏"添加微软账户"选项，离线/外置登录及已有微软账户的显示、刷新均不受影响；
// 将来恢复时删除下一行（或改回 View.VISIBLE）即可
addMicrosoftAccount.setVisibility(View.GONE);
addLoginServer.setOnClickListener(this);

// 恢复后应为
addOfflineAccount.setOnClickListener(this);
addMicrosoftAccount.setOnClickListener(this);
addLoginServer.setOnClickListener(this);
```

恢复步骤：
1. 删除上述两行注释与 `addMicrosoftAccount.setVisibility(View.GONE);`
2. 在 `addOfflineAccount.setOnClickListener(this);` 与 `addLoginServer.setOnClickListener(this);` 之间补回 `addMicrosoftAccount.setOnClickListener(this);`

无需改动其他任何文件（布局 XML、Accounts.java、CreateAccountDialog 均未动过）。

## 常见问题

**Q：覆盖安装提示"签名不一致"或安装失败？**
A：确认用的是 `fclzzy-release.jks`（密码/alias 见"签名"一节）构建的 release 包，且包名仍为 `com.zzy.fclzzy`。装过上游 FCL 的设备上两者是不同应用、会并存（不叫覆盖失败）。

**Q：push 了 version_map.json，用户没收到更新提示？**
A：依次检查——raw.githubusercontent 有几分钟 CDN 缓存；`versionCode` 是否大于用户当前版本；beta 条目在自动检查中会被跳过，需手动"检查更新"；用户是否点过"忽略此版本"（`ignore_update`）。

**Q：发了新公告，老用户看不到？**
A：公告 `id` 没递增。用户隐藏公告后 `ignore_announcement ≥ id` 的一律不再显示，每次新公告必须递增 `id`。

**Q：UpdateDialog 里"打开 Releases 页"404？**
A：只有预发行版时 `releases/latest` 不存在预发行版指向，404 属正常；更新检测走 version_map.json 不受影响。发了第一个正式版（非 pre-release）后自愈。

**Q：CI 构建的是 release 还是 debug？**
A：`build.yml` matrix 自 2026-12-04 起只构建 **arm64-v8a**（此前为 5 架构 all/arm/arm64/x86/x86_64，其余架构不再出包）；本仓库 owner 下跑 `assemblerelease`，PR 与非本仓库 owner 跑 `assemblefordebug`。tag push 走 `release.yml`（复用 build.yml）自动建 Release，使用内置 `GITHUB_TOKEN`，无需配置 Secret；tag 含 beta/alpha/rc 时自动标记预发行。

**Q：CI 里没配 FCL_KEYSTORE_PASSWORD 也能出正式签名包？**
A：是。构建脚本内置默认密码，环境变量只为换 keystore/密码的场合预留。

**Q：`sync-version-map.yml` 一直红？**
A：它现在只做本地校验（JSON 合法性 + url 命名约定），红 = `version_map.json` 不合法或 url 不符合 `releases/download/<版本>/FCL_zzy-release-<版本>-arm64-v8a.apk` 形态，按报错修正即可；不再访问任何上游仓库。

**Q：单架构包和 all 包怎么选？**
A：**对外只发 arm64-v8a 包**（2026-12-04 既定决策，CI matrix 与 version_map url 均已只认 `FCL_zzy-release-<版本>-arm64-v8a.apk`）；`-Darch=arm64` 只含 arm64-v8a + 对应 JRE（`bin-arm64.tar.xz`）+ 对应 natives，体积小。`all` 等其他架构包仅在本地按需自建，不对外发布。

**Q：构建后 `code/FCL/src/main/assets/game/*.sha1` 出现 diff？**
A：`updateBuiltinJarSha1` 自动续期内置 jar 校验值，正常现象，随代码一起提交即可。

**Q：怎么确认 keystore 还健在？**
A：见"签名与覆盖安装"一节的 keytool 命令与证书指纹。

## 会话交接：2026-12-03 fork 化改造记录（防止上下文丢失）

本节写给**没有任何历史对话上下文**的新会话/新人。改造已全部完成并随 v0.0.1-beta 发布，以下是要点索引：

- **发生了什么**：原 fork（zzy89216-gif/zzy_FCL，已废弃可删）以"无上游历史的 squash 单提交"方式迁移到独立仓库 **zzy89216-gif/FCL_zzy**，随后完成全套 fork 化改造（应用名/包名/签名/公告/更新链/社群清理/协议主体/目录改名/CI），首版 `0.0.1-beta`（versionCode=1）已作为预发行发布，CI 全绿。全部差异见「与上游的差异清单」（**19 项**）。
- **已发布产物**：Release `0.0.1-beta`（预发行，5 架构 APK，此后收紧为只发 arm64-v8a）→ `0.0.2-beta`（versionCode=2，公告 Markdown 渲染 + 链接可点击，只发 arm64-v8a）→ `0.0.3-beta`（versionCode=3，UI 美化 + 设置页分区 + 仓库结构调整，只发 arm64-v8a）→ `0.0.4-beta`（versionCode=4，魔改一期：墨镜草方块图标 + CrazyEggs 彩蛋层 + UI 收纳瘦身，自 `crazy-mod` 分支合并发版）。均由 tag 触发 release.yml 自动构建上传。
- **待办事项（统一看 [Issues](https://github.com/zzy89216-gif/FCL_zzy/issues)，不在本文展开）**：
  - ~~Issue #1：公告链接可点击跳转~~（**已完成**，随 0.0.2-beta 发布，Issue 已关闭）。
  - 新待办统一开 Issue 并在此登记索引。
- **新会话上手顺序**：
  1. 通读本文（重点：签名与备份策略、发版 SOP、与上游的差异清单——**改代码前先看差异清单，不要破坏 fork 化成果**，尤其 namespace、`/sdcard/FCL_zzy` 目录名、keystore）；
  2. `git clone https://github.com/zzy89216-gif/FCL_zzy.git`（公开仓库，clone 无需凭据；push 由维护者提供 Token）；
  3. 构建/发版/公告严格按本文对应章节操作，**无需配置任何 Secret**（签名密码内置默认值）；
  4. 签名备份策略：仓库即备份，**永不删除仓库根的 `.jks` 文件**（详见「签名与覆盖安装」）。
- **已完成的验证（2026-12-03）**：CI 三工作流全绿；全仓残留扫描（QQ 群/赞助/gitee/旧链接/旧包名）清零；345 个 XML + 全部 JSON/YAML 合法性校验通过；线上公告（id=3）与 version_map 和 Release 资产名逐字核对一致。
- **第二轮（2026-12-04）改造记录**：公告 Markdown 渲染与链接跳转（0.0.2-beta）→ UI 美化（圆角体系/描边/布局精简）+ 设置页分区（常规/主题/背景/高级设置，隐藏录音权限残留入口）→ 仓库结构整理（模块入 `code/`，差异清单第 19 项）→ CI 流水线分层（Check Docs 新增、build 触发收紧、check-codes 加单元测试与失败报告上传、build 支持 dispatch 选 fordebug）→ 只发 arm64-v8a（第 18 项）→ 修转换器金样 bug（FCL→ZL 摇杆 deadZone/canLock 缺省与 Go 基准对齐，0.0.3-beta）。**全部编译变体（release/fordebug/单测）已云端实测通过**。
- **第三轮（2026-12-05）改造记录**：魔改一期先落 `crazy-mod` 分支，随 0.0.4-beta 以 fast-forward 并入 main 发布——图标全套墨镜草方块（含 `img_app.png`）、`CrazyEggs.kt` 彩蛋层（毒鸡汤/提示音/玄学实验室/退出确认/标题外号/启动吐槽）、公告自动收起、设置页次要色挪高级组、启动文案「开搞！」；全部改动带「魔改」注释，详见 CRAZY_MODS.md 与「魔改分支（crazy-mod）」一节。发版配套：CHANGELOG 定版段、version_map 新条目（versionCode=4）、README/本文版本同步、公告递增到 id=5。
- **编译纪律**：一律云端构建，禁止本地编译（见「编译方式」一节）。

## 附录：微软登录改动点与原代码

下架实施记录（2026-12-03，实施者 notice-login；恢复步骤见"恢复微软登录（如需）"一节）：

`code/FCL/src/main/java/com/tungsten/fcl/ui/account/AccountUI.java`（onCreate 内）：

```java
// 原代码（上游）
addOfflineAccount.setOnClickListener(this);
addMicrosoftAccount.setOnClickListener(this);
addLoginServer.setOnClickListener(this);

// 下架后（现状）
addOfflineAccount.setOnClickListener(this);
// 微软登录入口暂时下架：仅隐藏"添加微软账户"选项，离线/外置登录及已有微软账户的显示、刷新均不受影响；
// 将来恢复时删除下一行（或改回 View.VISIBLE）即可
addMicrosoftAccount.setVisibility(View.GONE);
addLoginServer.setOnClickListener(this);
```

- 仅删 1 行监听器注册、新增 1 行 `setVisibility(View.GONE)` 与 2 行注释；`onClick` 的微软分支保留（入口隐藏后不可达，恢复零成本）。
- 布局 `ui_account.xml`、`Accounts.java`、`CreateAccountDialog.kt` 及全部微软相关类均未改动；已有微软账户的加载、刷新、皮肤、自动登录、OAuth 重登走原路径，完全兼容。
