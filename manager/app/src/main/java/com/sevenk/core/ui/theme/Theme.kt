package com.sevenk.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import com.sevenk.core.data.repository.SettingsRepository
import com.sevenk.core.data.repository.SettingsRepositoryImpl
import com.sevenk.core.ui.LocalUiMode
import com.sevenk.core.ui.UiMode

enum class ColorMode(val value: Int) {
    SYSTEM(0),
    LIGHT(1),
    DARK(2);

    companion object {
        /** 兼容旧版本写入的 3~6（Monet/AMOLED）配置，统一收敛到三档基础主题。 */
        fun fromValue(value: Int) = when (value) {
            1, 4 -> LIGHT
            2, 5, 6 -> DARK
            else -> SYSTEM
        }
    }

    val isSystem: Boolean get() = this == SYSTEM
    val isDark: Boolean get() = this == DARK
}

data class AppSettings(
    val colorMode: ColorMode,
)

object ThemeController {
    fun getAppSettings(repo: SettingsRepository = SettingsRepositoryImpl()): AppSettings {
        // 只保留跟随系统 / 浅色 / 深色三档，不再读自定义配色。
        return AppSettings(ColorMode.fromValue(repo.themeMode))
    }
}

@Composable
fun KernelSUTheme(
    appSettings: AppSettings = ThemeController.getAppSettings(),
    uiMode: UiMode = LocalUiMode.current,
    content: @Composable () -> Unit
) {

    when (uiMode) {
        UiMode.Miuix -> MiuixKernelSUTheme(
            appSettings = appSettings,
            content = content
        )

        UiMode.Material -> MaterialKernelSUTheme(
            appSettings = appSettings,
            content = content
        )
    }
}

@Composable
@ReadOnlyComposable
fun isInDarkTheme(): Boolean {
    return when (LocalColorMode.current) {
        1 -> false // Force light mode
        2 -> true // Force dark mode
        else -> isSystemInDarkTheme() // Follow system
    }
}

val LocalColorMode = staticCompositionLocalOf { 0 }

val LocalEnableBlur = staticCompositionLocalOf { false }

val LocalEnableFloatingBottomBar = staticCompositionLocalOf { false }

val LocalEnableFloatingBottomBarBlur = staticCompositionLocalOf { false }

val LocalEnableNavigationBadge = staticCompositionLocalOf { true }

/**
 * 有背景壁纸、且开了「界面透明」时为 true。
 *
 * 顶栏/底栏据此不再绘制自己的模糊遮罩（见 util/BlurExt.kt 的 BlurredBar）：
 * 那样栏区域显示的就是 Scaffold 的半透明 surface，和页面背景完全一致，
 * 壁纸可以一路连续透过去，不会出现一条深色横条。
 *
 * 注意：只影响“背景”，标题/返回/页签等内容与交互一律保留。
 */
val LocalImmersiveBars = staticCompositionLocalOf { false }

/**
 * 「界面扁平化」开关(设置里的 flat_home,默认开)的运行时状态。
 *
 * 为 true 时:顶栏、底栏不再画自己的底色/模糊遮罩/选中药丸,页面卡片也不画底色 ——
 * 界面上只剩文字和图标,直接浮在壁纸上。模块页的方框保留(要拿来做美化)。
 *
 * 见 util/BlurExt.kt 的 BlurredBar / miuixBarColor 与 component/bottombar/BottomBarMiuix.kt。
 */
val LocalFlatUi = staticCompositionLocalOf { false }

val LocalModuleDescriptionMaxLines = staticCompositionLocalOf { 4 }
