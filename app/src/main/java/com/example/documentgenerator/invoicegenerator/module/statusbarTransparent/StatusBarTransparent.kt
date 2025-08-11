package com.example.documentgenerator.invoicegenerator.module.statusbarTransparent

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
fun StatusBarTransparent() {
    val view = LocalView.current
    SideEffect {
        val window = (view.context as? Activity)?.window ?: return@SideEffect
        window.statusBarColor = Color.Transparent.toArgb()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        // Optionally set light/dark status bar icons:
        val controller = WindowCompat.getInsetsController(window, view)
        controller.isAppearanceLightStatusBars = false  // false = light icons on dark bg
    }
}
