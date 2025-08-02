package com.example.documentgenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.documentgenerator.invoicegenerator.module.bottombar.BottomBarScreen
import com.example.documentgenerator.invoicegenerator.module.dataclasses.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.dataclasses.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.dataclasses.ProductDataViewModel
import com.example.documentgenerator.ui.theme.DocumentGeneratorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val companyDataViewModel = ViewModelProvider(this)[CompanyDataViewModel::class.java]
        val productDataViewModel = ViewModelProvider(this)[ProductDataViewModel::class.java]
        val customerDataViewModel = ViewModelProvider(this)[CustomerDataViewModel::class.java]
        setContent {
            BottomBarScreen(companyDataViewModel = companyDataViewModel, productDataViewModel = productDataViewModel, customerDataViewModel = customerDataViewModel)
        }
    }
}

