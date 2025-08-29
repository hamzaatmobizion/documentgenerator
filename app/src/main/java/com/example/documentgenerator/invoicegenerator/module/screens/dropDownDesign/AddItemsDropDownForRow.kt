package com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.ProductsRowDesign
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel

@Composable
fun AddItemsDropDownForRow(productDataViewModel: ProductDataViewModel = viewModel(), showSelectedItem:(Int, String, Double, Long)->Unit){
    val productList by productDataViewModel.getAllProducts().collectAsStateWithLifecycle(emptyList())
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)
//        .background(color = colorResource(R.color.background_color))
        .padding(10.dp)){
        LazyColumn {
            items(productList){products->
                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp))
                ProductsRowDesign(
                    productName = products.productName,
                    productDescription = products.productDescription,
                    productPrice = products.price,
                    productQuantity = products.productQuantity, onClick = {
                        showSelectedItem(products.productId,products.productName, products.price, products.productQuantity)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemsDropDown(
    productDataViewModel: ProductDataViewModel = viewModel(),
    showSelectedItem: (Int, String, Double, Long) -> Unit
) {
    val productList by productDataViewModel.getAllProducts()
        .collectAsStateWithLifecycle(emptyList())
    var expand by remember { mutableStateOf(false) }
    var selectedProductName by remember { mutableStateOf("Add Items") }
    ExposedDropdownMenuBox(expanded = expand, onExpandedChange = { expand = !expand }) {
        OutlinedTextField(
            value = "Add Items",
            onValueChange = {},
            readOnly = true,
            label = { Text("Product") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expand) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expand,
            onDismissRequest = { expand = false },
            modifier = Modifier.height(300.dp)
        ) {
            productList.forEach { product ->
                DropdownMenuItem(
                    text = {
                        Column {
                            Spacer(
                                modifier = Modifier
                                    .height(10.dp)
                                    .fillMaxWidth()
                            )
                            Text(
                                stringResource(R.string.product_name_) + product.productName,

                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                            Text(
                                stringResource(R.string.product_description_) + product.productDescription,
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                            Text(
                                stringResource(R.string.product_price_) + "${product.price}",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    },
                    onClick = {
                        showSelectedItem(
                            product.productId,
                            product.productName,
                            product.price,
                            product.productQuantity
                        )
                        expand = false
                    }
                )
            }
        }
    }
}