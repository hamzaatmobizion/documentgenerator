package com.example.documentgenerator.invoicegenerator.module.screens

import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign.SwipeToDeleteOrderItem
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.generateUniqueKey.generateOrderKey
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.createPdf
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign.AddItemsDropDown
import com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign.CompanyDropDown
import com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign.CustomerDropDown
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign.ItemsOrderHeaderDesign
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign.ItemsOrderRowDesign
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign.TotalAmount
import com.example.documentgenerator.invoicegenerator.module.viewmodel.OrderItemsDataViewModel


@SuppressLint("SuspiciousIndentation", "RememberReturnType")
@Composable
fun AddOrderScreen(
    navController: NavController,
    orderId: Int? = null,
    orderItemDataViewModel: OrderItemsDataViewModel = viewModel()
) {
//    var orderKey by remember { mutableStateOf("") }
    // Generate order key only when creating a new order


    var customerNote by remember { mutableStateOf("") }
    var selectedCustomerName by remember { mutableStateOf("Customer Name") }
    var selectedCustomerAddress by remember { mutableStateOf("") }
    var selectedCustomerContactNumber by remember { mutableStateOf("") }
    var selectedCompanyName by remember { mutableStateOf("Company Name") }
    var selectedCompanyAddress by remember { mutableStateOf("") }
    var selectedCompanyContactNumber by remember { mutableStateOf("") }
    val selectedProductItem = remember { mutableStateListOf<OrderItem>() }

    var selectedProductName by remember { mutableStateOf("name") }
    var selectedProductPrice by remember { mutableStateOf(0f) }
    var selectedProductQuantity by remember { mutableStateOf(0L) }
    var showCustomersDropDown by remember { mutableStateOf(false) }
    var addItemsDropDown by remember { mutableStateOf(false) }

    val hideKeyboard = LocalFocusManager.current
    val context = LocalContext.current
    val activity = context as? Activity

    val isEditing = orderId != null
    val orderKey = remember {
        mutableStateOf(
            orderId?.let { "" } ?: generateOrderKey()
        )
    }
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
        Log.d("AddOrderScreen", "orderId = ${selectedOrder?.orderId}, selectedOrder = $selectedOrder, items = ${existingOrderItems.size}")

        if (!hasLoaded.value && selectedOrder != null && existingOrderItems.isNotEmpty()) {
            selectedCustomerName = selectedOrder!!.customerName
            customerNote = selectedOrder!!.note
            orderKey.value = selectedOrder!!.orderKey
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
            if (isEditing)"Modify Order" else "Add Order", fontWeight = FontWeight.Bold, fontSize = 20.sp,
            modifier = Modifier.padding(top = 50.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding( start = 10.dp, end = 10.dp)
        ) {
            OutlinedTextField(
                value = orderKey.value,
                onValueChange = {},
                readOnly = true,
                label = { Text("OrderKey") },
                modifier = Modifier
                    .fillMaxWidth()
            )

//            CompanyDropDown(selectedCompanyName = selectedCompanyName, onCompanySelected = {selectedCompanyName = it})
            CompanyDropDown(selectedCompanyName = selectedCompanyName, onCompanySelected = {name, address, contactNumber->
                selectedCompanyName = name
                selectedCompanyAddress = address
                selectedCompanyContactNumber = contactNumber
            })

//            CustomerDropDown(selectedCustomerName = selectedCustomerName, onCustomerSelected = {selectedCustomerName=it})
            CustomerDropDown(selectedCustomerName = selectedCustomerName, onCustomerSelected = {name, address, contactNumber->
                selectedCustomerName = name
                selectedCustomerAddress = address
                selectedCustomerContactNumber = contactNumber
            })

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
                modifier = Modifier
                    .fillMaxWidth()
//                    .padding()
            )
            AddItemsDropDown { productId, description, price, quantity ->
                selectedProductItem.add(
                    OrderItem(orderId = 0, productId = productId, description = description, price = price, quantity = 1)
                )
            }
            if (selectedProductItem.isNotEmpty()) {
                    val totalAmount = selectedProductItem.sumOf {
                        (it.price ?: 0.0) * (it.quantity ?: 0L)
                    }
                    Row(modifier = Modifier.fillMaxWidth()) {
//                            Button(onClick = {
//
//                                Toast.makeText(context, "click preview", Toast.LENGTH_SHORT).show()
//                            }) {
//                                Text("Preview")
//                            }
                        Button(onClick = {
                            activity?.let {
                                createPdf(
                                    activity = it,
                                    fileName = "invoice_${orderKey.value}",
                                    orderKey = orderKey.value,
                                    customerName = selectedCustomerName,
                                    customerAddress = selectedCustomerAddress,
                                    customerContactNumber = selectedCustomerContactNumber,
                                    note = customerNote,
                                    items = selectedProductItem,
                                    totalAmount = totalAmount
                                ) { pdfFile ->
                                    if (pdfFile != null) {
                                        Toast.makeText(context, "PDF saved at ${pdfFile.absolutePath}", Toast.LENGTH_LONG).show()
                                    }
                                }
                            }
                        }) {
                            Text("Preview")
                        }

                        SaveOrderItemsButton(onClick = {
                            hideKeyboard.clearFocus()
                            if (orderId == null) {
                                // Insert new order
                                orderItemDataViewModel.insertOrderItemData(
                                    selectedCustomerName,
                                    customerNote,
                                    totalAmount,
                                    selectedProductItem.toList()
                                )
                            } else {
                                // Update existing order
                                orderItemDataViewModel.updateOrderItemData(
                                    orderId,
                                    selectedCustomerName,
                                    customerNote,
                                    totalAmount,
                                    selectedProductItem.toList()
                                )
                            }
                            Toast.makeText(context, "Successfully saved", Toast.LENGTH_LONG).show()
//                            navController.navigate(NavigationRoutes.homeScreen + "/0") {
////                        popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
//                                popUpTo(0)
//                                launchSingleTop = true
//                            }
                        })
                    }



                LazyColumn (modifier = Modifier.padding(bottom = 40.dp)){

                    item {
                        ItemsOrderHeaderDesign()
                    }
                    itemsIndexed(
                        selectedProductItem,
//                        key = { index, item -> "${item.productId}_$index" }
                        key = { index, item -> item.productId to index }
                    ) { index, selectedProduct ->
                        selectedProduct.description?.let { description ->
                            selectedProduct.price?.let { price ->
                                selectedProduct.quantity?.let { quantity ->
                                    SwipeToDeleteOrderItem(selectedProduct, onRemove = {
                                        orderItemDataViewModel.deleteOrderItemAndUpdateTotal(
                                            orderItem = selectedProduct,
                                            customerName = selectedCustomerName,
                                            note = customerNote
                                        )
                                        selectedProductItem.remove(selectedProduct)

//                                        orderItemDataViewModel.deleteOrderItem(selectedProduct)
//                                        if (orderId != null) {
//                                            orderItemDataViewModel.updateOrderItemData(
//                                                orderId,
//                                                selectedCustomerName,
//                                                customerNote,
//                                                totalAmount,
//                                                selectedProductItem.toList()
//                                            )
//                                        }
//                                        selectedProductItem.remove(selectedProduct)
                                    }) {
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
                    }
                    item {
                        TotalAmount(totalAmount)
                    }
//                    item {
//                        Row(modifier = Modifier.fillMaxWidth()) {
////                            Button(onClick = {
////
////                                Toast.makeText(context, "click preview", Toast.LENGTH_SHORT).show()
////                            }) {
////                                Text("Preview")
////                            }
//                            Button(onClick = {
//                                activity?.let {
//                                    createPdfFromHtml(
//                                        activity = it,
//                                        fileName = "invoice_${orderKey.value}",
//                                        orderKey = orderKey.value,
//                                        customerName = selectedCustomerName,
//                                        note = customerNote,
//                                        items = selectedProductItem,
//                                        totalAmount = totalAmount
//                                    ) { pdfFile ->
//                                        if (pdfFile != null) {
//                                            Toast.makeText(context, "PDF saved at ${pdfFile.absolutePath}", Toast.LENGTH_LONG).show()
//                                        }
//                                    }
//                                }
//                            }) {
//                                Text("Preview")
//                            }
//
//                            SaveOrderItemsButton(onClick = {
//                            hideKeyboard.clearFocus()
//                            if (orderId == null) {
//                                // Insert new order
//                                orderItemDataViewModel.insertOrderItemData(
//                                    selectedCustomerName,
//                                    customerNote,
//                                    totalAmount,
//                                    selectedProductItem.toList()
//                                )
//                            } else {
//                                // Update existing order
//                                orderItemDataViewModel.updateOrderItemData(
//                                    orderId,
//                                    selectedCustomerName,
//                                    customerNote,
//                                    totalAmount,
//                                    selectedProductItem.toList()
//                                )
//                            }
//                                Toast.makeText(context, "Successfully saved", Toast.LENGTH_LONG).show()
////                            navController.navigate(NavigationRoutes.homeScreen + "/0") {
//////                        popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
////                                popUpTo(0)
////                                launchSingleTop = true
////                            }
//                        })
//                        }
//
//
//                    }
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



