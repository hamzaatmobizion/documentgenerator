package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product
import com.example.documentgenerator.invoicegenerator.module.dataclasses.ProductDataViewModel

@Composable
fun ProductScreen (modifier: Modifier, productDataViewModel: ProductDataViewModel){
    val product= Product(24, "Bike", "70cc bike", 165000, 1)
    LaunchedEffect(Unit) {
        productDataViewModel.updateProductData(product)
    }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ){

        Text(text = "Product Screen", fontSize = 20.sp)
    Text(text = "Product Id: ${product.productId}")
    Text(text = "Product Name: ${product.productName}")
    Text(text = "Product Description: ${product.productDescription}")
    Text(text = "Product Price: ${product.price}")
    Text(text = "Product Quantity: ${product.productQuantity}")
    }
}