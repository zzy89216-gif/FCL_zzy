<div align="center">
    <img width="75" src="/code/FCL/src/main/res/drawable/img_app.png"></img>
</div>

<h1 align="center">FCL_zzy</h1>

<div align="center">

[![Android CI](https://github.com/zzy89216-gif/FCL_zzy/actions/workflows/build.yml/badge.svg)](https://github.com/zzy89216-gif/FCL_zzy/actions/workflows/build.yml)
[![Downloads](https://img.shields.io/github/downloads/zzy89216-gif/FCL_zzy/total?style=flat-square&color=f18cb9&cacheSeconds=300)](https://github.com/zzy89216-gif/FCL_zzy/releases)
[![Release](https://img.shields.io/github/v/release/zzy89216-gif/FCL_zzy?style=flat-square&color=f18cb9&include_prereleases&cacheSeconds=300)](https://github.com/zzy89216-gif/FCL_zzy/releases)

[![Discord](https://img.shields.io/badge/Discord-red?logo=discord&logoColor=white)](https://discord.gg/dbHTApYNYJ)

</div>

> ✨ **项目简介**  
> 「FCL_zzy」是由 [zzy89216-gif](https://github.com/zzy89216-gif) 维护的 Android 平台 Minecraft: Java Edition 启动器，基于 [FCL-Team/FoldCraftLauncher](https://github.com/FCL-Team/FoldCraftLauncher) 的个人长期修改版。启动器沿用 [HMCL](https://github.com/HMCL-dev/HMCL) 的核心功能，使用 [Amethyst-Android](https://github.com/AngelAuraMC/Amethyst-Android)（PojavLauncher 系）后端，让您能在移动设备上畅玩 Java 版 MC，支持模组加载与全版本运行。

> 📌 **关于本仓库**  
> 这是我的个人长期项目，会在 FCL 的基础上持续加入自己的修改与功能。使用问题或建议请到 [Issues](https://github.com/zzy89216-gif/FCL_zzy/issues) 提出，也欢迎加入 [Discord 社区](https://discord.gg/dbHTApYNYJ) 交流。

> 🧪 **当前状态**  
> 当前版本 `0.0.3-beta`（测试版），适合尝鲜与测试。想长期稳定使用请用我的另一个项目 [ZyNova](https://github.com/zzy89216-gif/ZyNova)。微软账户登录入口暂时隐藏（离线 / 外置登录不受影响），恢复方式见维护文档。

> 📚 **维护者入口**：构建、签名、发版、公告与更新配置等维护信息见 [docs/MAINTENANCE.md](docs/MAINTENANCE.md)。

> 🎭 **魔改版整活（crazy-mod 分支）**：戴墨镜的草方块图标、每日毒鸡汤、玄学实验室（连点标题 7 次）、启动吐槽弹窗、魔性退出确认、非重要公告自动收起、设置页收纳瘦身。全部为纯彩蛋/文案/收纳改动，不影响启动与下载功能，详见 [CRAZY_MODS.md](CRAZY_MODS.md)。

---

## 🚀 核心特性

✅ **全版本支持**  
- 原生支持 Minecraft 全版本（包括最新快照）
- 模组加载器支持：Forge/NeoForge/LiteLoader/OptiFine/Fabric/Quilt/Cleanroom...

⚙️ **功能亮点**  
- 内置多版本 Java 运行时（Java 8/17/21/25）同时支持导入Java
- 虚拟鼠标与自定义按键映射
- 支持 FCL/ZalithLauncher2 控制布局互转，导入 ZL2 布局自动转换
- 光影支持（需VirGL/Zink/MG渲染器）
- 动态资源管理（模组/整合包/材质/光影/存档）
- 个性化主题定制（背景/颜色方案）
- 支持[渲染器插件化](https://github.com/ShirosakiMio/FCLRendererPlugin)

---

## 🎮 使用截图

<div align="center">
  <img src="/.github/images/ui_main_light.jpg" width="30%" alt="浅色界面">
  <img src="/.github/images/ui_main_dark.jpg" width="30%" alt="深色界面">
  <img src="/.github/images/game.jpg" width="30%" alt="游戏画面">
</div>

---

## 📜 开源协议

本项目采用 **[GPL-3.0 License](https://www.gnu.org/licenses/gpl-3.0.html)** 授权

---

## 🤝 致谢

本项目基于 [FCL-Team/FoldCraftLauncher](https://github.com/FCL-Team/FoldCraftLauncher) 修改，感谢上游项目。

### 相关项目
- [HMCL](https://github.com/HMCL-dev/HMCL)：核心功能来源（fclcore 移植自 `org.jackhuang.hmcl`）
- [Boat 及其相关项目](https://github.com/AOF-Dev/Boat)
- [Amethyst-Android](https://github.com/AngelAuraMC/Amethyst-Android)（PojavLauncher Android fork）：JVM 启动与渲染后端
- [authlib-injector](https://github.com/yushijinhun/authlib-injector)
- [EasyTier](https://github.com/EasyTier/EasyTier)：局域网联机组网底层
- [Terracotta](https://github.com/burningtnt/Terracotta)：基于 EasyTier 的联机方案（Terracotta 模块 JNI 封装）
- [TouchController](https://github.com/TouchController/TouchController)：触摸控制器依赖
- [NG-GL4ES](https://github.com/ShirosakiMio/NG-GL4ES)：gl4es fork 渲染器
- [FCLRendererPlugin](https://github.com/ShirosakiMio/FCLRendererPlugin)：渲染器插件扩展
- [FCLDriverPlugin](https://github.com/FCL-Team/FCLDriverPlugin)：驱动（Turnip 等）插件扩展

### 依赖

本启动器使用了以下开源库：

| 库 | 版权 | 许可证 | 官方链接 |
|---|---|---|---|
| Amethyst-Android（PojavLauncher Android fork） | AngelAuraMC | GPL-3.0 | https://github.com/AngelAuraMC/Amethyst-Android |
| AndroidX（appcompat / constraintlayout / core-ktx / core-splashscreen / datastore / lifecycle / material / palette / recyclerview / viewpager2 / room） | The Android Open Source Project | Apache-2.0 | https://developer.android.com/jetpack |
| ANGLE | The ANGLE Project Authors | BSD-3-Clause | https://chromium.googlesource.com/angle/angle |
| Apache Commons（IO / Compress） | The Apache Software Foundation | Apache-2.0 | https://commons.apache.org/ |
| bhook（ByteHook，exit code 捕获） | ByteDance | MIT | https://github.com/bytedance/bhook |
| Caciocavallo / cacio-tta（AWT 支持） | FCL-Team | GPL-2.0 + Classpath Exception | https://github.com/FCL-Team/caciocavallo17 |
| chardet（编码探测） | Glavo | MPL-1.1 / GPL-3.0 / LGPL-3.0 | https://github.com/Glavo/java-chardet |
| constant-pool-scanner | Jenkins 社区 | CDDL-1.0 / GPL-2.0 | https://github.com/jenkinsci/constant-pool-scanner |
| control-converter（FCL↔ZL2 控制布局转换语义基准） | NingZeStudio | MIT | https://github.com/anylyralabs/control-converter |
| discord-rpc | Discord Inc. | MIT | https://github.com/discord/discord-rpc |
| EasyTier（Terracotta 内嵌组网底层） | EasyTier Authors | LGPL-3.0 | https://github.com/EasyTier/EasyTier |
| Gamepad Remapper | Mathias-Boulay | LGPL-3.0 | https://github.com/Mathias-Boulay/android_gamepad_remapper |
| Glide | Google Inc. | Apache-2.0 | https://github.com/bumptech/glide |
| Gson | Google Inc. | Apache-2.0 | https://github.com/google/gson |
| jelf | fornwall | MIT | https://github.com/fornwall/jelf |
| JNA（Java Native Access） | JNA contributors | Apache-2.0 / LGPL-2.1 | https://github.com/java-native-access/jna |
| jsoup | Jonathan Hedley | MIT | https://github.com/jhy/jsoup |
| junrar | junrar contributors | UnRAR freeware license | https://github.com/junrar/junrar |
| Kotlin（kotlin-stdlib / kotlinx-coroutines / kotlinx-serialization） | JetBrains s.r.o. | Apache-2.0 | https://github.com/JetBrains/kotlin |
| LWJGL 3（官方 jar + Android 源码补丁） | Lightweight Java Game Library Project | BSD-3-Clause | https://github.com/LWJGL/lwjgl3 |
| lz4-java | Glavo | Apache-2.0 | https://github.com/Glavo/lz4-java |
| Markwon（公告正文 Markdown 渲染） | Dimitry Ivanov (noties) | MIT | https://github.com/noties/Markwon |
| Mesa 3D（OSMesa / Kopper-Zink） | The Mesa Authors | MIT | https://gitlab.freedesktop.org/mesa/mesa |
| MobileGlues | MobileGL-Dev | LGPL-2.1 | https://github.com/MobileGL-Dev/MobileGlues |
| NanoHTTPD | NanoHTTPD contributors | BSD-3-Clause | https://github.com/nanohttpd/nanohttpd |
| NG-GL4ES（gl4es fork 渲染器） | BZLZHH / ShirosakiMio | MIT | https://github.com/ShirosakiMio/NG-GL4ES |
| oboe | Google Inc. | Apache-2.0 | https://github.com/google/oboe |
| OpenAL Soft | Chris Robinson | LGPL-2.1 | https://github.com/kcat/openal-soft |
| OpenJDK（多架构运行时，FCL-Team 自建发布） | Oracle / OpenJDK contributors | GPL-2.0 + Classpath Exception | https://github.com/FCL-Team/Android-OpenJDK-Build |
| OpenNBT | Steveice10（GeyserMC） | MIT | https://github.com/GeyserMC/OpenNBT |
| pffft（OpenAL Soft 内嵌） | Julien Pommier | 保留所有权利（ARR） | https://bitbucket.org/jpommier/pffft/src/master/ |
| SDL3 / SDL2 | Sam Lantinga | Zlib | https://github.com/libsdl-org/SDL |
| SimpleFPEWrapper | MobileGL-Dev | LGPL-3.0 | https://github.com/MobileGL-Dev/SimpleFPEWrapper |
| SPIRV-Cross（SPIR-V 反射/转换，natives aar） | Khronos Group | Apache-2.0 | https://github.com/KhronosGroup/SPIRV-Cross |
| Terracotta（联机模块 JNI 封装） | burningtnt | AGPL-3.0 | https://github.com/burningtnt/Terracotta |
| TouchController（触摸控制器 proxy-client-android） | fifthlight | LGPL-3.0 | https://github.com/TouchController/TouchController |
| tomlj | tomlj contributors | Apache-2.0 | https://github.com/tomlj/tomlj |
| virglrenderer | The Virgl Project | MIT | https://gitlab.freedesktop.org/virgl/virglrenderer |
| XZ for Java | Lasse Collin | 0BSD | https://tukaani.org/xz/java.html |
| ZipFileSystem（OpenJDK zipfs 移植模块） | OpenJDK contributors | GPL-2.0 + Classpath Exception | https://github.com/openjdk/jdk |
