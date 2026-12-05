# 🎭 CRAZY_MODS — zzy 魔改版整活清单

> 原则：只动文案、资源、提示音和纯展示逻辑；启动 / 下载 / 存档 / 登录等真实功能一律不碰。
> 所有随机彩蛋都包在 `runCatching` 里，就算炸了也只当无事发生。

## 第一期（crazy-mod 分支，已随 0.0.4-beta 并入 main 发布 · 2026-12-05）

### 🕶 图标魔改
- 全部 11 个启动器图标（legacy / adaptive 前景 / 圆形）替换为「戴墨镜的草方块」：
  `code/FCL/src/main/res/mipmap*`，尺寸与原文件一一对应。
- 应用内菜单 logo（游戏内悬浮菜单的 FCL 图标）`drawable/img_app.png` 同步重绘为同款
  （955×973 与原尺寸一致，绘制源直接取自新前景图标，风格零偏差）。

### 🥚 彩蛋系统（新文件 `code/FCL/src/main/java/com/tungsten/fcl/util/CrazyEggs.kt`）
- **每日毒鸡汤**：进主界面 35% 概率弹随机吐槽 Toast，每天最多一次。
- **开机提示音**：每天第一次进主界面播一声短促 beep（ToneGenerator，零资源文件）。
- **玄学实验室**：连点主界面标题 7 次 → 提示音 + 「今日方块幸运值 / 运势」对话框
  （第 4 次起会开始剧透「再点 N 下有惊喜…大概」）。
- **启动吐槽**：点「开搞！」后 30% 概率把启动弹窗标题换成
  「正在给方块注入灵魂…」「正在与显卡进行友好协商…」等随机吐槽。
- **魔性退出确认**：主界面按返回退出前弹随机魔性确认框（防误退 + 彩蛋二合一）。
- **每日随机外号**：主页标题尾部每天换一个外号（赛博方块修仙版 / 究极缝合怪 / …）。

### 🧹 UI 瘦身
- 非重要公告展示 10 秒后自动收起，主界面不再被公告常驻占掉 40% 宽度
  （`ui/main/MainUI.java`；重要公告仍需手动隐藏）。
- 启动器设置页：低频装饰项「次要色（浅色/深色）」从主题组整组挪进「高级设置」
  （`ui/setting/LauncherSettingAdapter.kt`；存储 key 与 tag 全部保留，功能零变化）。
- 主界面启动按钮文案：`启动 → 开搞！`（英文 `Launch → GO!`）。

### 📦 资源
- 新增彩蛋字符串/数组：`values/strings.xml` 与 `values-zh/strings.xml` 的 `crazy_*` 段。

## 接入点（便于回溯）

| 文件 | 改动 |
| --- | --- |
| `activity/MainActivity.kt` | 标题连点彩蛋、退出确认、开机问候/提示音、标题外号 |
| `game/LauncherHelper.kt` | 启动弹窗标题随机吐槽 |
| `ui/main/MainUI.java` | 公告自动收起 |
| `ui/setting/LauncherSettingAdapter.kt` | theme2 组挪入高级 |
| `res/values*/strings.xml` | `crazy_*` 文案与 `launch` 文案 |
| `res/mipmap*` | 墨镜草方块图标 |
| `res/drawable/img_app.png` | 应用内菜单 logo 同步重绘 |
| `util/CrazyEggs.kt` | 彩蛋核心（新增） |

想回退某一条：直接按上表定位文件，搜 `魔改` 注释即可。
