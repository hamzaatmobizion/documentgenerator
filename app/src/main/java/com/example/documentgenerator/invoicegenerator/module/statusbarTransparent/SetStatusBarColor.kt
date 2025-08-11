package com.example.documentgenerator.invoicegenerator.module.statusbarTransparent

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@Composable
fun SetStatusBarColor(color: Color, darkIcons:Boolean) {
    val systemUiController = rememberSystemUiController()
    val statusBarColor = color// Example Teal

    SideEffect {
        systemUiController.setStatusBarColor(
            color = statusBarColor,
            darkIcons = darkIcons // change based on color brightness
        )
    }
}
