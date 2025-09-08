package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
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
    val product = Product(24, "Bike", "70cc bike", 165000.0, 33)
    val updatedProduct = Product(
        productName = "updated_Bike",
        productDescription = "70cc bike_Updated",
        price = 84732.0,
        productQuantity = 10
    )
    val hideKeyboard = LocalFocusManager.current
    val productsList by productDataViewModel.getAllProducts()
        .collectAsStateWithLifecycle(emptyList())
    var searchQuery by remember { mutableStateOf("") }
    val filterList = remember(searchQuery, productsList) {
        if (searchQuery.isBlank()) productsList
        else productsList.filter {
            it.productName.contains(searchQuery, ignoreCase = true) ||
                    it.productDescription.contains(searchQuery, ignoreCase = true)
        }
    }
//    LaunchedEffect(Unit) {
//        productDataViewModel.updateProductData(product)

//    productDataViewModel.insertProductData(
//        product.productName,
//        product.productDescription,
//        product.price,
//        product.productQuantity
//    ) // working correct

//    }
    BackHandler(enabled = searchQuery.isNotBlank()) {
        searchQuery=""
        hideKeyboard.clearFocus()
    }
    SetStatusBarColor(color = Color.White, darkIcons = true)
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .pointerInput(Unit){
                detectTapGestures(onTap = {
                    hideKeyboard.clearFocus()
                })
            }
//            .background(color = colorResource(R.color.main_color))
    ) {

//        Text(text = "Product Screen", fontSize = 20.sp)
//    Text(text = "Product Id: ${product.productId}")
//    Text(text = "Product Name: ${product.productName}")
//    Text(text = "Product Description: ${product.productDescription}")
//    Text(text = "Product Price: ${product.price}")
//    Text(text = "Product Quantity: ${product.productQuantity}")

//        Text(
//            stringResource(R.string.products_list),
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold,
////            color = colorResource(R.color.text_color),
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(top = 20.dp, bottom = 20.dp),
//            textAlign = TextAlign.Center
//        )
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search product") },
            placeholder = { Text("Search product...") },
            singleLine = true,
            readOnly = false,
            trailingIcon = {
                if (searchQuery.isNotBlank() && filterList.isEmpty()) {
                    IconButton(onClick = {
                        searchQuery = ""
                        hideKeyboard.clearFocus()
                    }) {
                        Icon(Icons.Filled.Close, contentDescription = "clear_search_text")
                    }
                } else {
                    IconButton(onClick = {
                        hideKeyboard.clearFocus()
                    }) {
                        Icon(Icons.Filled.Search, contentDescription = "search_button")
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, end = 15.dp, top = 10.dp, bottom = 10.dp)
        )
        if (filterList.isEmpty() && searchQuery.isNotBlank()){
            Text("No product found")
        }else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
//                .background(color = colorResource(R.color.main_color))
//                .clip(shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
//                .background(color = colorResource(R.color.background_color))
                    .padding(start = 10.dp, end = 10.dp)
//                .fillMaxSize()
//                .background(color = colorResource(R.color.background_color))
//                .padding(start = 10.dp, end = 10.dp)
            ) {
//                items(productsList.reversed()) { products ->
                items(filterList.reversed()) { products ->
//                Text(text = "Product Id: ${products.productId}")
//                Text(text = "Product Name: ${products.productName}")
                    Spacer(modifier = Modifier.height(5.dp))
                    ProductsRowDesign(
                        productName = products.productName,
                        productDescription = products.productDescription,
                        productPrice = products.price,
                        productQuantity = products.productQuantity,
                        onClick = {
                            parentNavController.navigate(NavigationRoutes.AddProductScreen + "/${products.productId}")
                        }
                    )
                    Spacer(modifier = Modifier.height(5.dp))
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
}