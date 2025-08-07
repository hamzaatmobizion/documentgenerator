package com.example.documentgenerator

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.documentgenerator.invoicegenerator.module.navigation.ContentScreens
import com.example.documentgenerator.invoicegenerator.module.navigation.MainScreensNavigation


@Composable
fun MainApp() {
    val navHostController = rememberNavController()
    MainScreensNavigation(navHostController)

}