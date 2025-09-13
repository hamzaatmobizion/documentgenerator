package com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.ProductsRowDesign
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel
import kotlinx.coroutines.delay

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

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun AddItemsDropDown(
//    productDataViewModel: ProductDataViewModel = viewModel(),
//    showSelectedItem: (Int, String, Double, Long) -> Unit
//) {
//    var searchProduct by remember { mutableStateOf("") }
//    val productList by productDataViewModel.getAllProducts()
//        .collectAsStateWithLifecycle(emptyList())
//    var expand by remember { mutableStateOf(false) }
//    var selectedProductName by remember { mutableStateOf("Add Items") }
//    ExposedDropdownMenuBox(expanded = expand, onExpandedChange = { expand = !expand }) {
//        OutlinedTextField(
//            value = "Add Items",
//            onValueChange = {},
//            readOnly = true,
//            label = { Text("Product") },
//            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expand) },
//            modifier = Modifier
//                .menuAnchor()
//                .fillMaxWidth()
//        )
//        ExposedDropdownMenu(
//            expanded = expand,
//            onDismissRequest = { expand = false },
//            modifier = Modifier.height(300.dp)
//        ) {
//            productList.forEach { product ->
//                DropdownMenuItem(
//                    text = {
//                        Column {
//                            Spacer(
//                                modifier = Modifier
//                                    .height(10.dp)
//                                    .fillMaxWidth()
//                            )
//                            Text(
//                                stringResource(R.string.product_name_) + product.productName,
//
//                                fontWeight = FontWeight.Bold,
//                                maxLines = 1
//                            )
//                            Text(
//                                stringResource(R.string.product_description_) + product.productDescription,
//                                fontSize = 12.sp,
//                                color = Color.Gray
//                            )
//                            Text(
//                                stringResource(R.string.product_price_) + "${product.price}",
//                                fontSize = 12.sp,
//                                color = Color.Gray
//                            )
//                        }
//                    },
//                    onClick = {
//                        showSelectedItem(
//                            product.productId,
//                            product.productName,
//                            product.price,
//                            product.productQuantity
//                        )
//                        expand = false
//                    }
//                )
//            }
//        }
//    }
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemsDropDown(
    productDataViewModel: ProductDataViewModel = viewModel(),
    showSelectedItem: (Int, String, Double, Long, String?) -> Unit
) {
    val productList by productDataViewModel.getAllProducts()
        .collectAsStateWithLifecycle(emptyList())

//    var expand by remember { mutableStateOf(false) }
    var selectedProductName by remember { mutableStateOf("Add Items") }
    val hideKeyboard = LocalFocusManager.current
    var expanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredList = remember(searchQuery, productList) {
        if (searchQuery.isBlank()) productList
        else productList.filter {
            it.productName.contains(searchQuery, ignoreCase = true) ||
                    it.productDescription.contains(searchQuery, ignoreCase = true)
        }
    }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        hideKeyboard.clearFocus()
        Box(
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
                .padding(top = 8.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                .clickable { expanded = true }
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Add Items",
                    fontSize = 16.sp
                )
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            }
        }

//        ExposedDropdownMenu(
//            expanded = expand,
//            onDismissRequest = { expand = false },
//            modifier = Modifier.height(300.dp)
//        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
                searchQuery = ""
            },
            modifier = Modifier
                .fillMaxSize()
//                .heightIn(max = 300.dp)
        ) {
            // Search field INSIDE dropdown
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                },
                label = { Text("Add Items") }, placeholder = { Text("Search product...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                singleLine = true,
                readOnly = false
            )
            if (filteredList.isEmpty()) {
                DropdownMenuItem(
                    text = { Text("No product found") },
                    onClick = {},
                    enabled = false
                )
            } else {
                filteredList.forEach { product ->
                    DropdownMenuItem(
                        text = {
                            Column {
                                Text(
                                    text = stringResource(R.string.product_name_) + product.productName,
                                    fontWeight = FontWeight.Bold, maxLines = 1
                                )
                                Text(
                                    text = stringResource(R.string.product_description_) + product.productDescription,
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                    maxLines = 1
                                )
                                Text(
                                    text = stringResource(R.string.product_price_) + "${product.price}",
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                    maxLines = 1
                                )
                            }
                        },
                        onClick = {
                            selectedProductName = product.productName
                            showSelectedItem(
                                product.productId,
                                product.productName,
                                product.price,
                                product.productQuantity,
                                product.productImageUri
                            )
                            searchQuery = ""
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}