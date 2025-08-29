package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.Button
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.generateUniqueKey.generateOrderKey
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign.AddItemsDropDown
import com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign.AddItemsDropDownForRow
import com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign.CustomerDropDown
import com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign.CustomersDropDownRow
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign.ItemsOrderHeaderDesign
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign.ItemsOrderRowDesign
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign.TotalAmount
import com.example.documentgenerator.invoicegenerator.module.viewmodel.OrderItemsDataViewModel


@Composable
fun AddOrderScreen(
    navController: NavController,
    orderId: Int? = null,
    orderItemDataViewModel: OrderItemsDataViewModel = viewModel()
) {
//    var orderKey by remember { mutableStateOf("") }
    // Generate order key only when creating a new order
    val orderKey = remember {
        mutableStateOf(
            orderId?.let { "" } ?: generateOrderKey()
        )
    }

    var customerNote by remember { mutableStateOf("") }
    var selectedCustomerName by remember { mutableStateOf("Customer Name") }
    val selectedProductItem = remember { mutableStateListOf<OrderItem>() }

    var selectedProductName by remember { mutableStateOf("name") }
    var selectedProductPrice by remember { mutableStateOf(0f) }
    var selectedProductQuantity by remember { mutableStateOf(0L) }
    var showCustomersDropDown by remember { mutableStateOf(false) }
    var addItemsDropDown by remember { mutableStateOf(false) }
    val hideKeyboard = LocalFocusManager.current

    val selectedOrder by orderId?.let {
        orderItemDataViewModel.getOrderById(it).collectAsStateWithLifecycle(null)
    } ?: remember { mutableStateOf(null) }

    val existingOrderItems by orderId?.let {
        orderItemDataViewModel.getOrderItemsByOrderId(it).collectAsState(initial = emptyList())
    } ?: remember { mutableStateOf(emptyList()) }

    val hasLoaded = remember { mutableStateOf(false) }

    BackHandler {

        // Navigate to bottom bar Customer tab (index 0)
        navController.navigate(NavigationRoutes.homeScreen + "/0") {
//            popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
            popUpTo(0)
            launchSingleTop = true
        }
//        navController.popBackStack()
    }
    LaunchedEffect(selectedOrder, existingOrderItems) {
        if (!hasLoaded.value && selectedOrder != null && existingOrderItems.isNotEmpty()) {
            selectedCustomerName = selectedOrder!!.customerName
            customerNote = selectedOrder!!.note
            selectedProductItem.clear()
            selectedProductItem.addAll(existingOrderItems)
            hasLoaded.value = true
        }
    }


    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    hideKeyboard.clearFocus()
                })
            }) {
        Text(
            "Add Order", fontWeight = FontWeight.Bold, fontSize = 20.sp,
            modifier = Modifier.padding(top = 50.dp, bottom = 20.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 20.dp, start = 10.dp, end = 10.dp)
        ) {
            OutlinedTextField(
                value = orderKey.value,
                onValueChange = {},
                readOnly = true,
                label = { Text("OrderKey") },
                modifier = Modifier
                    .fillMaxWidth()
            )
//            Row(
//                verticalAlignment = Alignment.CenterVertically, modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(top = 10.dp)
//            ) {

//                Text(
//                    selectedCustomerName, fontSize = 20.sp, textAlign = TextAlign.Start,
//                    modifier = Modifier
//                        .weight(.8f)
//                        .padding(10.dp)
//                )
//                IconButton(onClick = {
//                    addItemsDropDown = false
//                    hideKeyboard.clearFocus()
//                    showCustomersDropDown = !showCustomersDropDown
//                }) {
//                    Icon(
//                        imageVector = if (showCustomersDropDown) Icons.Filled.ArrowDropUp else Icons.Filled.ArrowDropDown,
//                        contentDescription = "CustomerArrowDropDown",
//                    )
//
//                }

                CustomerDropDown(selectedCustomerName = selectedCustomerName, onCustomerSelected = {selectedCustomerName=it})
//            }
//            if (showCustomersDropDown) {
////                CustomersDropDownRow {
////                    selectedCustomerName = it
////                    showCustomersDropDown = false
////                }
//                CustomerDropDown(selectedCustomerName = selectedCustomerName, onCustomerSelected = {
//                    selectedCustomerName =it
//                })
//            }
//            BasicTextField(
//                value = customerNote,
//                onValueChange = {
//                    customerNote = it
//                    showCustomersDropDown = false
//                },
//                singleLine = true,
//                textStyle = TextStyle(
//                    fontSize = 20.sp,
//                ),
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(top = 20.dp, bottom = 20.dp, start = 10.dp, end = 10.dp)
//                    .onFocusChanged {
//                        showCustomersDropDown = false
//                        addItemsDropDown = false
//                    },
//                decorationBox = { innerTextField ->
//                    if (customerNote.isEmpty()) {
//                        Text(
//                            text = "Enter note optional...",
//                            color = Color.LightGray,
//                            fontSize = 16.sp
//                        )
//                    }
//                    innerTextField() // Shows the user input
//                }
//            )

            OutlinedTextField(
                value = customerNote,
                onValueChange = {customerNote=it},
                singleLine = true,
                textStyle = TextStyle(fontSize = 16.sp),
                label = {
                    Text("Note")
                },
                placeholder = {
                    Text("note optional...",
//                        color = Color.LightGray
                    )
                },
//                colors = TextFieldDefaults.colors(
//                    focusedLabelColor = colorResource(R.color.text_color),
//                    unfocusedLabelColor = colorResource(R.color.text_color),
//                    focusedContainerColor = colorResource(R.color.background_color),
//                    unfocusedContainerColor = colorResource(R.color.main_color),
//                    focusedTextColor = colorResource(R.color.text_color),
//                    unfocusedTextColor = colorResource(R.color.text_color),
//                    focusedIndicatorColor = colorResource(R.color.text_color),
//                    unfocusedIndicatorColor = colorResource(R.color.background_color),
//                    cursorColor = colorResource(R.color.text_color)
//                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding()
            )
            AddItemsDropDown { productId, description, price, quantity ->
                selectedProductItem.add(
                    OrderItem(orderId = 0, productId = productId, description = description, price = price, quantity = 1)
                )
            }

//            Row(
//                verticalAlignment = Alignment.CenterVertically, modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(top = 10.dp)
//            ) {
//                Text(
//                    "Add items", textAlign = TextAlign.Start, fontSize = 20.sp,
//                    modifier = Modifier
//                        .weight(.8f)
//                        .padding(10.dp)
//                )
//                IconButton(onClick = {
//                    showCustomersDropDown = false
//                    hideKeyboard.clearFocus()
//                    addItemsDropDown = !addItemsDropDown
//                }) {
//                    Icon(
//                        imageVector = if (addItemsDropDown) Icons.Filled.ArrowDropUp else Icons.Filled.ArrowDropDown,
//                        contentDescription = "add_items_drop_down",
//                    )
//                }
//            }
//            if (addItemsDropDown) {
//
//                AddItemsDropDownForRow { productId, description, price, quantity ->
//                    selectedProductItem.add(
//                        OrderItem(
//                            orderId = 0, // will be set in ViewModel
//                            productId = productId,
//                            description = description,
//                            price = price,
//                            quantity = quantity
//                        )
//                    )
//                    addItemsDropDown = false
//                }
//            }
            if (selectedProductItem.isNotEmpty()) {
                LazyColumn {
                    val totalAmount = selectedProductItem.sumOf {
                        (it.price ?: 0.0) * (it.quantity ?: 0L)
                    }

                    item {
                        ItemsOrderHeaderDesign()
                    }
//                    items(selectedProductItem) { selectedProduct ->
//                        ItemsRowDesign(
//                            selectedItemName = selectedProduct.name,
//                            selectedItemPrice = selectedProduct.price,
//                            initialQuantity = selectedProduct.quantity
//                        )
//                    }
                    itemsIndexed(selectedProductItem) { index, selectedProduct ->
                        selectedProduct.description?.let { description ->
                            selectedProduct.price?.let { price ->
                                selectedProduct.quantity?.let { quantity ->
                                    ItemsOrderRowDesign(
                                        selectedItemId = selectedProduct.productId,
                                        selectedItemName = description,
                                        selectedItemPrice = price,
                                        initialQuantity = quantity,
                                        onQuantityChange = { newQty ->
                                            selectedProductItem[index] =
                                                selectedProduct.copy(quantity = newQty)
                                        },
                                        onPriceChange = { newPrice ->
                                            selectedProductItem[index] =
                                                selectedProduct.copy(price = newPrice)
                                        }
                                    )
                                }
                            }
                        }
                    }
                    item {
                        TotalAmount(totalAmount)
                    }
                    item {

//                        SaveItemsButton(onClick = {
//                            orderItemDataViewModel.insertOrderItemData(
//                                selectedCustomerName,
//                                customerNote,
//                                selectedProductItem.toList()
//                            )
//                        })
                        SaveOrderItemsButton(onClick = {
                            hideKeyboard.clearFocus()
                            if (orderId == null) {
                                // Insert new order
                                orderItemDataViewModel.insertOrderItemData(
                                    selectedCustomerName,
                                    customerNote,
                                    selectedProductItem.toList()
                                )
                            } else {
                                // Update existing order
                                orderItemDataViewModel.updateOrderItemData(
                                    orderId,
                                    selectedCustomerName,
                                    customerNote,
                                    selectedProductItem.toList()
                                )
                            }
                            navController.navigate(NavigationRoutes.homeScreen + "/0") {
//                        popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                                popUpTo(0)
                                launchSingleTop = true
                            }
                        })


                    }
                }
            }
        }
    }
}

@Composable
fun SaveOrderItemsButton(onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.End, modifier = Modifier.fillMaxWidth()) {

        Button(
            onClick = { onClick() },
//        colors = ButtonDefaults.buttonColors(
//        containerColor = colorResource(R.color.main_color)
//    )
        ) {
            Text("Save")
        }
    }
}



