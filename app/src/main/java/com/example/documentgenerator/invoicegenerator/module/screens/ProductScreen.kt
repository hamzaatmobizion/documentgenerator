package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.ProductsRowDesign
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.SetStatusBarColor
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel

@Composable
fun ProductScreen(
    navController: NavController,
    parentNavController: NavController,
    modifier: Modifier,
    productDataViewModel: ProductDataViewModel
) {
    val product = Product(24, "Bike", "70cc bike", 165000f, 33)
    val updatedProduct = Product(
        productName = "updated_Bike",
        productDescription = "70cc bike_Updated",
        price = 84732f,
        productQuantity = 10
    )
    val productsList by productDataViewModel.getAllProducts()
        .collectAsStateWithLifecycle(emptyList())
//    LaunchedEffect(Unit) {
//        productDataViewModel.updateProductData(product)

//    productDataViewModel.insertProductData(
//        product.productName,
//        product.productDescription,
//        product.price,
//        product.productQuantity
//    ) // working correct

//    }
    SetStatusBarColor(color = colorResource(R.color.main_color), darkIcons = false)
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.main_color))
    ) {

//        Text(text = "Product Screen", fontSize = 20.sp)
//    Text(text = "Product Id: ${product.productId}")
//    Text(text = "Product Name: ${product.productName}")
//    Text(text = "Product Description: ${product.productDescription}")
//    Text(text = "Product Price: ${product.price}")
//    Text(text = "Product Quantity: ${product.productQuantity}")

        Text(
            stringResource(R.string.products_list),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.text_color),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, bottom = 20.dp),
            textAlign = TextAlign.Center
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
//                .background(color = colorResource(R.color.main_color))
//                .clip(shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
                .background(color = colorResource(R.color.background_color))
                .padding(start = 10.dp, end = 10.dp)
//                .fillMaxSize()
//                .background(color = colorResource(R.color.background_color))
//                .padding(start = 10.dp, end = 10.dp)
        ) {
            items(productsList.reversed()) { products ->
//                Text(text = "Product Id: ${products.productId}")
//                Text(text = "Product Name: ${products.productName}")
                Spacer(modifier = Modifier.height(10.dp))
                ProductsRowDesign(
                    productName = products.productName,
                    productDescription = products.productDescription,
                    productPrice = products.price,
                    productQuantity = products.productQuantity,
                    onClick = {
                        parentNavController.navigate(NavigationRoutes.AddProductScreen + "/${products.productId}")
                    }
                )
                Spacer(modifier = Modifier.height(10.dp))
                /*
                Text(buildAnnotatedString { withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)){
                    append("Product Name: ")
                }
                append(products.productName)},
                    maxLines = 1)
//                Text(text = "Product Description: ${products.productDescription}")
                Text(buildAnnotatedString { withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)){
                    append("Product Description: ")
                }
                append(products.productDescription)},
                    maxLines = 1)
//                Text(text = "Product Price: ${products.price}")
                Text(buildAnnotatedString { withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)){
                    append("Product Price: ")
                }
                append(products.price.toString())},
                    maxLines = 1)
//                Text(text = "Product Quantity: ${products.productQuantity}")
                Text(buildAnnotatedString { withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)){
                    append("Product Quantity: ")
                }
                append(products.productQuantity.toString())},
                    maxLines = 1)
                Row (modifier = Modifier.fillMaxWidth().padding(top = 5.dp), horizontalArrangement = Arrangement.SpaceEvenly){
                    Button(onClick = {
                        productDataViewModel.deleteProduct(products.productId)
                    }, colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red, contentColor = Color.White,
                    )) {
                        Text("Delete")
                    }
                    Button(onClick = {
                        productDataViewModel.updateSelectedProduct(products)
                        parentNavController.navigate(NavigationRoutes.AddProductScreen + "/${products.productId}")
//                        productDataViewModel.updateProductData(products.productId, productName = updatedProduct.productName, productDescription = updatedProduct.productDescription, productPrice = updatedProduct.price, productQuantity = updatedProduct.productQuantity)
                    }) { Text("Edit") }
                }
                Spacer(modifier = Modifier.height(20.dp))
                */
            }
        }
    }
}