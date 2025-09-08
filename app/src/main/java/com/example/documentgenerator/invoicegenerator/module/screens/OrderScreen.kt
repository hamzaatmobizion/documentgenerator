package com.example.documentgenerator.invoicegenerator.module.screens

import android.annotation.SuppressLint
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Order
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.OrderRowDesign
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.OrdersRowDesign
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.SetStatusBarColor
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.OrderItemsDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel

//@SuppressLint("StateFlowValueCalledInComposition")
//@Composable
//fun OrderScreen(
//    navController: NavController,
//    modifier: Modifier,
//    customerDataViewModel: CustomerDataViewModel,
//    companyDataViewModel: CompanyDataViewModel,
//    productDataViewModel: ProductDataViewModel, orderDataViewModel: OrderDataViewModel
//) {
////    val customer = customerDataViewModel.customerData.collectAsState().value
////    val customer = customerDataViewModel.customerData.collectAsState().value
////    val company = companyDataViewModel.companyData.collectAsState().value
////    val product = productDataViewModel.productData.collectAsState().value
//
//    val getOrdersList by orderDataViewModel.getAllOrders().collectAsStateWithLifecycle(emptyList())
//
////    val getCustomers by customerDataViewModel.getAllCustomers()
////        .collectAsStateWithLifecycle(emptyList())
//    val getCustomers = customerDataViewModel.getAllCustomers()
//        .collectAsState(null).value
//
//    val customer = getCustomers?.lastOrNull()
////    val getCompanies by companyDataViewModel.getAllCompanies().collectAsStateWithLifecycle(
////        emptyList()  // for show all list
////    )
//    val getCompanies = companyDataViewModel.getAllCompanies().collectAsState(null).value
////    val company = getCompanies.getOrNull(0) // for any index of list
//    val company = getCompanies?.lastOrNull()
////    val getProducts by productDataViewModel.getAllProducts().collectAsStateWithLifecycle(
////        emptyList()
////    )
//    val getProducts = productDataViewModel.getAllProducts().collectAsState(null).value
//
//    val product = getProducts?.lastOrNull()
////    val product = getProducts.getOrNull(0)
//
//
//    val order =
//        if (company != null && customer != null && product != null) {
//            Order(
//                orderId = 3,
//                companyName = company.companyName,
//                customerId = customer.customerId,
//                customerName = customer.customerName,
//                productName = product.productName,
//                productId = product.productId,
//                quantity = product.productQuantity
//            )
//        } else {
//            null
//        }
//
//
//    if (order != null) {
//        orderDataViewModel.insertOrder(
//            companyName = order.companyName,
//            customerId = order.customerId,
//            customerName = order.customerName,
//            productName = order.productName,
//            productId = order.productId,
//            quantity = order.quantity
//        )
//    }
//
//    SetStatusBarColor(color = colorResource(R.color.main_color), darkIcons = false)
//    Column(
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = modifier
//            .fillMaxSize()
//            .background(color = colorResource(R.color.main_color))
//    ) {
////        Text("Order Screen", fontSize = 20.sp)
////        Text("Order Id: ${order?.orderId}")
////        Text("Company Name: ${order?.companyName}")
////        Text("Customer Id: ${order?.customerId}")
////        Text("Customer Name: ${order?.customerName}")
////        Text("Product Name: ${order?.productName}")
////        Text("Product Id: ${order?.productId}")
////        Text("Quantity: ${order?.quantity}")
//
//        Text(
//            stringResource(R.string.orders_list),
//            color = colorResource(R.color.text_color),
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(top = 20.dp, bottom = 20.dp),
//            textAlign = TextAlign.Center
//        )
//        LazyColumn(
//            modifier = Modifier
//                .fillMaxSize()
////                .background(color = colorResource(R.color.main_color))
////                .clip(shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
//                .background(color = colorResource(R.color.background_color))
//                .padding(start = 10.dp, end = 10.dp)
//        ) {
//            items(getOrdersList.reversed()) { orders ->
//                Spacer(modifier = Modifier
//                    .fillMaxWidth()
//                    .height(10.dp))
//                OrdersRowDesign(
//                    orderId = orders.orderId,
//                    companyName = orders.companyName,
//                    customerId = orders.customerId,
//                    customerName = orders.customerName,
//                    productId = orders.productId,
//                    productName = orders.productName,
//                    quantity = orders.quantity
//                )
//                Spacer(modifier = Modifier
//                    .fillMaxWidth()
//                    .height(10.dp))
////                Text("Order Id: ${orders.orderId}")
////                Text("Company Name: ${orders.companyName}")
////                Text("Customer Id: ${orders.customerId}")
////                Text("Customer Name: ${orders.customerName}")
////                Text("Product Name: ${orders.productName}")
////                Text("Product Id: ${orders.productId}")
////                Text("Quantity: ${orders.quantity}")
////                Spacer(modifier = Modifier.height(20.dp))
//            }
//        }
//    }
//}

//----------> working fine with custom search bar

@Composable
fun OrderScreen(
    navController: NavController,
    parentNavController: NavController,
    modifier: Modifier=Modifier,
    orderItemsViewModel: OrderItemsDataViewModel = viewModel()
) {
    val ordersList by orderItemsViewModel.getAllOrders().collectAsStateWithLifecycle(emptyList())
    val allOrderItems by orderItemsViewModel.getOrderItems().collectAsStateWithLifecycle(emptyList())

    val hideKeyboard = LocalFocusManager.current
    var searchQuery by remember { mutableStateOf("") }
    val filterList = remember (searchQuery, ordersList){
        if (searchQuery.isBlank()) ordersList
        else{
            ordersList.filter {
                it.orderKey.contains(searchQuery, ignoreCase = true)||
                        it.customerName.contains(searchQuery, ignoreCase = true)||
                        it.note.contains(searchQuery,ignoreCase = true)||
                        it.createdAt.contains(searchQuery, ignoreCase = true)||
                        it.modifyAt.contains(searchQuery, ignoreCase = true)
            }
        }
    }
    val orderAmounts = remember(ordersList, allOrderItems) {
        ordersList.associateWith { order ->
            allOrderItems
                .filter { it.orderId == order.orderId }
                .sumOf { (it.price ?: 0.0) * (it.quantity ?: 0L) }
        }
    }


    SetStatusBarColor(color = Color.White, darkIcons = true)
    BackHandler(enabled = searchQuery.isNotBlank()) {
        searchQuery = ""
        hideKeyboard.clearFocus()
    }

    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    hideKeyboard.clearFocus()
                })
            }
//            .background(color = colorResource(R.color.main_color))
    ) {
//        Text(
//            stringResource(R.string.orders_list),
////            color = colorResource(R.color.text_color),
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(top = 20.dp, bottom = 20.dp),
//            textAlign = TextAlign.Center
//        )
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search order") },
            placeholder = { Text("Search order...") },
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
                        Icon(Icons.Outlined.Search, contentDescription = "search_button")
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, end = 15.dp, top = 10.dp, bottom = 10.dp)
        )

        if (filterList.isEmpty() && searchQuery.isNotBlank()){
            Text("No order found")
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
//                .background(color = colorResource(R.color.background_color))
                .padding(start = 10.dp, end = 10.dp)
        ) {
//            items(ordersList) { order ->
            items(filterList) { order ->
                Spacer(modifier = Modifier.height(5.dp))

//                OrderRowDesign(
//                    orderId = order.orderId,
//                    customerName = order.customerName,
//                    note = order.note,
//                    onClick = {
//                        parentNavController.navigate(NavigationRoutes.AddOrderScreen+"/${order.orderId}")
//                    }
//                )
                val amount = orderAmounts[order] ?: 0.0
                OrderRowDesign(order = order, totalAmount = amount) {
                    parentNavController.navigate(NavigationRoutes.AddOrderScreen + "/${order.orderId}")
                }
//                Card(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(4.dp)
//                        .clickable {
//                            parentNavController.navigate(NavigationRoutes.AddOrderScreen+"/${order.orderId}")
//                        },
////                    colors = CardDefaults.cardColors(containerColor = Color.White),
//                    elevation = CardDefaults.cardElevation(4.dp)
//                ) {
//                    Column(modifier = Modifier.padding(12.dp)) {
//                        Text("Order ID: ${order.orderId}", fontWeight = FontWeight.Bold)
//                        Text("Customer: ${order.customerName}")
//                        if (order.note.isNotEmpty()) {
//                            Text("Note: ${order.note}")
//                        }
//                    }
//                }

                Spacer(modifier = Modifier.height(5.dp))
            }
        }
    }
}


//@Composable
//fun OrderRowDesign(orderId:Int, customerName:String,note:String, onClick: () -> Unit){
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(4.dp)
//            .clickable {
//                onClick()
//            },
////                    colors = CardDefaults.cardColors(containerColor = Color.White),
//        elevation = CardDefaults.cardElevation(4.dp)
//    ) {
//        Column(modifier = Modifier.padding(
//            10.dp
//        )) {
//            Text("Order ID: $orderId", fontWeight = FontWeight.Bold)
//            Text("Customer: $customerName")
//            if (note.isNotEmpty()) {
//                Text("Note: ${note}")
//            }
//        }
//    }
//}