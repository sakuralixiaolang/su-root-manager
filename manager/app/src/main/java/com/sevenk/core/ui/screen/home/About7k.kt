package com.sevenk.core.ui.screen.home

/**
 * 「关于 su root管理器」说明文案(Markdown)。
 * Miuix 与 Material 两套首页共用,避免两处不一致。
 */
/**
 * 开屏公告的**标题**。
 *
 * ⚠️ v2.26：标题和正文一起算"公告指纹"（见 `ui/util/AnnouncementPrefs.kt` 的 `keyOf`），
 *    用来判断"是不是出了新公告"。改标题或改正文都会让指纹变 ⇒ 老用户会再看到一次公告，
 *    所以改文案之前先想一下：这是"真出了新公告"还是只是想改个错别字?
 */
internal const val ANNOUNCEMENT_TITLE = "su root管理器 是免费开源的"

/**
 * 开屏公告的正文。
 *
 * ⚠️ v2.26 起**不再每次冷启动都弹**：只在"公告指纹变了"（真出了新公告）时弹一次；
 *    用户还能在设置里打开「不再显示公告」彻底关掉。
 *    判据全在 `ui/util/AnnouncementPrefs.kt`，这里只放文案。
 */
internal val ANNOUNCEMENT_TEXT = """
### su root管理器 是免费开源软件

- 本项目基于 **KernelSU** 与 **7kimisu** 二次开发，遵循上游开源协议，源码公开：https://github.com/sakuralixiaolang/su-root-manager
- **完全免费**：没有付费版、没有会员、没有卡密、没有激活码，也不卖任何东西。
- 如果你是花钱买来的，请立刻找卖家退款、举报。

### 致谢

由衷感谢 **KernelSU** 及其作者 **weishu(tiann)**、**7kimisu** 及其贡献者，以及所有社区贡献者把项目开源。

- KernelSU：https://github.com/tiann/KernelSU
- 7kimisu：https://github.com/hartgerinktarcila-design/7kimisu

### 一点提醒

- 刷机、刷入内核模块有风险，操作前请先备份；因使用本软件造成的后果请自负。
- 源码遵循上游开源协议，欢迎自行构建、审查。

**玩得开心 ~**
"""

/** 首页状态卡上那行文字(固定,不可自定义) */
internal const val STATUS_CARD_TEXT = "希望以后你能开心"

internal val ABOUT_7K_TEXT = """
### 这是什么

**su root管理器** 是一款基于 KernelSU / 7kimisu 的第三方管理器(非官方分支)，在 KernelSU 的基础上做了二次修改。

内核侧保留了 7kimisu 的信任机制：内核在编译期写死了签名，**只信任本管理器** —— 换成官方 KernelSU 管理器反而拿不到 root。
本分支同时同步了 tiann/KernelSU 上游的 SELinux hide 修复，管理器主题精简为跟随系统 / 浅色 / 深色三档。

### 有哪些功能

- **隐身模式**：开启后管理器界面伪装成「未安装」，超级用户 / 模块等页面全部隐藏。
  密令可自定义(默认 `*#*#70707#*#*`)，自定义后会自动备份到 `/data/adb/sevenk/stealth_code`，卸载重装也不丢。
  退出方式：拨密令。
- **个性化**：状态卡图片、背景壁纸、界面透明、下雪、巨魔雨、重力感应(跟随手机倾斜)。
  状态卡上那行字固定为「希望以后你能开心」；下雪与巨魔雨默认开启。
- **模块 / 超级用户 / 授权管理**：KernelSU 原有功能全部保留。
- 官方「检查更新」已关闭，不会被导到官方版本。

### 获取更新与源码

- **GitHub**：https://github.com/sakuralixiaolang/su-root-manager
- 源码、更新说明和构建方法都在仓库里。

### 版本怎么配

- 判定规则是「**内核 UAPI ≥ 管理器 UAPI**」，所以内核比管理器新也能正常用。
- 内核过旧时，首页会提示「需要更新内核」，点提示即可安装。
- **想更新内核模块**：进「安装」页 → 选「直接安装」→ 装完重启。
  (从别的管理器转过来也是这条路：先在那边给本应用 root 权限，再回来点直接安装。)
- 更换包名或签名后，内核必须重刷一次(内核只认签名)。

### 致谢

本项目基于 **KernelSU** 与 **7kimisu** 二次开发。感谢 KernelSU 作者 weishu(tiann)、7kimisu 及所有社区贡献者将项目开源。

- KernelSU：https://github.com/tiann/KernelSU
- 7kimisu：https://github.com/hartgerinktarcila-design/7kimisu

### 说明

- 本项目**免费开源**，遵循上游 KernelSU 的开源协议(GPL-2.0 / GPL-3.0)，不附加任何额外限制。
- 刷机有风险，操作前请先备份。

**如果你是从别人那买来的，那你就是被骗了。**
""".trimIndent()
