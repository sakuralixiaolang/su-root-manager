# su root管理器

这是一个基于 [7kimisu](https://github.com/hartgerinktarcila-design/7kimisu)（KernelSU 第三方分支）维护的 Android root 管理器分支。

应用显示名改为 **su root管理器**；包名仍为 `com.sevenk.core`，签名校验和内核认主规则保持不变，已有安装可直接覆盖升级。

## 本分支的改动

### 内核：SELinux hide 同步

- 在 7kimisu v2.34.5 基础上保留原有 SELinux hide 补丁
- 合入 [tiann/KernelSU](https://github.com/tiann/KernelSU) 上游最新相关修复：
  - #3945 `kernel: remove useless code`
  - #4128 `Restore locking when opening SELinux status file`
  - #4129 `parse context and access once in selinux hide`
  - #4141 `Preserve original SELinux callbacks across hook rollback`
  - #4148 `Fix SELinux policy reads after rule updates`
  - #4000 仅合入 `util.h` / `selinux_hide.c` 的 AVC 兼容头文件部分，不改 `supercall/perm.c`
- 未全量同步上游 UAPI，不触碰 `xposed_data` / `xposed_file` 类型
- 构建配置保持 `KSU_VERSION_PIN=32650`、`KSU_MANAGER_MIN_GEN=2`、管理器包名 `com.sevenk.core` 和原签名哈希

### 管理器：主题精简与改名

- 主题只保留「跟随系统 / 浅色 / 深色」三档
- 删除调色板风格、强调色、莫奈配色、AMOLED 选项及相关界面入口
- 旧版本保存的主题设置会自动归一到三档模式
- 应用默认名称及中文资源统一为 **su root管理器**
- `manager-next` 默认名称和构建文档同步更新
- 原有隐身模式、壁纸、特效和界面开关保持不变

## 验证状态

- 管理器：`:app:compileDebugKotlin` 与 `:app:assembleDebug` 构建通过；APK 实测包名 `com.sevenk.core`、应用名 `su root管理器`
- 内核模块：DDK `android12-5.10`、`KSU_VERSION_PIN=32650`、`KSU_MANAGER_MIN_GEN=2` 编译通过
  - 产物：`kernelsu.ko`，420352 字节
  - SHA-256：`9dc83038ef1234a1a52078226c3e283e7d6ce5a96fafd5b27af011a8d16aea6d`
  - 已确认包含 `my_inode_setxattr` 与 `selinux_inode_setxattr_hook`

本仓库当前维护源码；本地构建产物不随源码提交。本地没有原发布签名密钥，因此不发布 debug 签名的 APK，以免无法覆盖已有安装。

## 构建

管理器 APK（需要 Android SDK、JDK 21）：

```bash
cd manager
./gradlew :app:assembleRelease -PPREBUILT_NATIVE=1 \
  -PKSU_NAME="su root管理器" \
  -PKSU_VERSION_CODE=32650 -PKSU_VERSION_NAME=su-root-X.Y.Z \
  -PKEYSTORE_FILE=<签名库> -PKEYSTORE_PASSWORD=*** -PKEY_ALIAS=*** -PKEY_PASSWORD=***
```

内核模块：按目标 KMI 使用对应 DDK 编译 `kernel/`，本分支已验证 `android12-5.10`；构建时固定 `KSU_VERSION_PIN=32650`、`KSU_MANAGER_MIN_GEN=2`。刷机前备份 boot 分区。

## 上游与许可

- 上游项目：[7kimisu](https://github.com/hartgerinktarcila-design/7kimisu)、[KernelSU](https://github.com/tiann/KernelSU)
- 内核目录 `kernel/`：GPL-2.0-only
- 其余目录：GPL-3.0-or-later
- 协议原文见 `LICENSE` 与 `kernel/LICENSE`

## 免责声明

刷机、刷入内核模块和修改系统有风险，请先备份并在确认可恢复后再操作；因使用本仓库内容造成的后果由使用者自行承担。
