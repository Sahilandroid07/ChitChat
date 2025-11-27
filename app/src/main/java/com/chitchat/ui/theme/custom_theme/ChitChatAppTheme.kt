package com.chitchat.ui.theme.custom_theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import com.chitchat.ui.theme.customtheme.ChitChatShapes
import com.chitchat.ui.theme.customtheme.ChitChatTypoDefault
import com.chitchat.ui.theme.customtheme.ChitChatTypography

object ChitChatAppTheme {
    val colorScheme: ChitChatColorSchema
    @Composable
    @ReadOnlyComposable
    get() = LocalColorScheme.current

    val typography: ChitChatTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalTypography.current

    val shapes: ChitChatShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalShapes.current
}

internal val LocalColorScheme = staticCompositionLocalOf { ChitChatColorSchema() }
internal val LocalTypography = staticCompositionLocalOf { ChitChatTypography() }
internal val LocalShapes = staticCompositionLocalOf { ChitChatShapes() }