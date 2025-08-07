package com.example.documentgenerator.invoicegenerator.module.dataclasses

import androidx.compose.ui.graphics.vector.ImageVector

data class NavItems(
    val label: String,
    val selectedIcon: ImageVector,
    val unSelectedIcon: ImageVector,
    val route: String
)