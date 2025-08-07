package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.room.util.wrapMappedColumns
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel
import kotlinx.coroutines.flow.firstOrNull


@Composable
fun AddProductScreen(
    navController: NavController,
    productId: Int?,
    productDataViewModel: ProductDataViewModel
) {
    var productName by remember { mutableStateOf("") }
    var productDescription by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var productQuantity by remember { mutableStateOf("") }
//    val selectedProduct by productDataViewModel.productData.collectAsState()
//    val isEditing = selectedProduct != null
    val isEditing = productId != null
    val selectedProduct by produceState<Product?>(initialValue = null, productId) {
        if (productId != null) {
            value = productDataViewModel.getProductById(productId).firstOrNull()
        }
    }

    var context = LocalContext.current
    val hideKeyboard = LocalFocusManager.current

    BackHandler {
        productDataViewModel.updateSelectedProduct(null)
        navController.navigate(NavigationRoutes.homeScreen + "/1") {
//            popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
//            popUpTo(navController.graph.id)
            popUpTo(0)
            launchSingleTop = true
        }
//        navController.popBackStack()
    }

    // auto fill previous values for edit
    LaunchedEffect(selectedProduct?.productId) {
        if (selectedProduct != null) {
            productName = selectedProduct!!.productName
            productDescription = selectedProduct!!.productDescription
            productPrice = selectedProduct!!.price.toString()
            productQuantity = selectedProduct!!.productQuantity.toString()
        } else {
            productName = ""
            productDescription = ""
            productPrice = ""
            productQuantity = ""
        }
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 50.dp)
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    hideKeyboard.clearFocus()
                })
            }
    ) {
        Text(
            if (isEditing) "Edit Product Data" else "Add Product Data",
            fontSize = 20.sp,
            modifier = Modifier.padding(top = 20.dp)
        )
        OutlinedTextField(
            value = productName,
            onValueChange = {
                productName = it

            },
            label = {
                Text("Product Name")
            }, maxLines = 1,
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp, start = 20.dp, end = 20.dp)

        )

        OutlinedTextField(
            value = productDescription, onValueChange = {
                productDescription = it

            },
            label = {
                Text("Product Description")
            }, maxLines = 1, modifier = Modifier.fillMaxWidth().padding(top = 10.dp, start = 20.dp, end = 20.dp)
        )

        OutlinedTextField(value = productPrice, onValueChange = {
            productPrice = it

        },
            label = {
                Text("Price")
            }, maxLines = 1, modifier = Modifier.fillMaxWidth().padding(top = 10.dp, start = 20.dp, end = 20.dp), placeholder = {
                Text("e.g., 99.99", color = Color.LightGray)
            }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = productQuantity, onValueChange = {
                productQuantity = it
            },
            label = {
                Text("Quantity")
            }, maxLines = 1, modifier = Modifier.fillMaxWidth().padding(top = 10.dp, start = 20.dp, end = 20.dp),
            placeholder = {
                Text("0", color = Color.LightGray)
            }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
        )


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(onClick = {
                if (productName.isNotEmpty() && productDescription.isNotEmpty() && productPrice.isNotEmpty() && productQuantity.isNotEmpty()) {
                    if (isEditing) {
                        selectedProduct?.let {


                            productDataViewModel.updateProductData(
                                productId = it.productId,
                                productName = productName,
                                productDescription = productDescription,
                                productPrice = productPrice.toFloat(),
                                productQuantity = productQuantity.toLong()
                            )
                        }
                    } else {

                        productDataViewModel.insertProductData(
                            productName = productName,
                            productDescription = productDescription,
                            productPrice = productPrice.toFloat(),
                            productQuantity = productQuantity.toLong()
                        )
                    }
//                    Toast.makeText(context, "Product added", Toast.LENGTH_SHORT).show()
                    productDataViewModel.updateSelectedProduct(null)
                    navController.navigate(NavigationRoutes.homeScreen + "/1") {
//                        popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                        popUpTo(0)
                        launchSingleTop = true
                    }
//                    navController.popBackStack()
                }
            }) {
                Text(text = if (isEditing) "Update" else "Add")
            }
//            Spacer(modifier = Modifier.width(20.dp))
            Button(onClick = {
                productDataViewModel.updateSelectedProduct(null)
                navController.navigate(NavigationRoutes.homeScreen + "/1") {
//                    popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                    popUpTo(0)
                    launchSingleTop = true
                }
//                navController.popBackStack()
            }) {
                Text(text = "Back")
            }
        }
    }
}