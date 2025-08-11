package com.example.documentgenerator.invoicegenerator.module.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Order
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.SetStatusBarColor
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.OrderDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel

@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun OrderScreen(
    navController: NavController,
    modifier: Modifier,
    customerDataViewModel: CustomerDataViewModel,
    companyDataViewModel: CompanyDataViewModel,
    productDataViewModel: ProductDataViewModel, orderDataViewModel: OrderDataViewModel
) {
//    val customer = customerDataViewModel.customerData.collectAsState().value
//    val customer = customerDataViewModel.customerData.collectAsState().value
//    val company = companyDataViewModel.companyData.collectAsState().value
//    val product = productDataViewModel.productData.collectAsState().value

    val getOrdersList by orderDataViewModel.getAllOrders().collectAsStateWithLifecycle(emptyList())

//    val getCustomers by customerDataViewModel.getAllCustomers()
//        .collectAsStateWithLifecycle(emptyList())
    val getCustomers = customerDataViewModel.getAllCustomers()
        .collectAsState(null).value

    val customer = getCustomers?.lastOrNull()
//    val getCompanies by companyDataViewModel.getAllCompanies().collectAsStateWithLifecycle(
//        emptyList()  // for show all list
//    )
    val getCompanies = companyDataViewModel.getAllCompanies().collectAsState(null).value
//    val company = getCompanies.getOrNull(0) // for any index of list
    val company = getCompanies?.lastOrNull()
//    val getProducts by productDataViewModel.getAllProducts().collectAsStateWithLifecycle(
//        emptyList()
//    )
    val getProducts = productDataViewModel.getAllProducts().collectAsState(null).value

    val product = getProducts?.lastOrNull()
//    val product = getProducts.getOrNull(0)


    val order =
        if (company != null && customer != null && product != null) {
            Order(
                orderId = 3,
                companyName = company.companyName,
                customerId = customer.customerId,
                customerName = customer.customerName,
                productName = product.productName,
                productId = product.productId,
                quantity = product.productQuantity
            )
        } else {
            null
        }


    if (order != null) {
        orderDataViewModel.insertOrder(
            companyName = order.companyName,
            customerId = order.customerId,
            customerName = order.customerName,
            productName = order.productName,
            productId = order.productId,
            quantity = order.quantity
        )
    }

    SetStatusBarColor(color = colorResource(R.color.main_color), darkIcons = false)
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
//        Text("Order Screen", fontSize = 20.sp)
//        Text("Order Id: ${order?.orderId}")
//        Text("Company Name: ${order?.companyName}")
//        Text("Customer Id: ${order?.customerId}")
//        Text("Customer Name: ${order?.customerName}")
//        Text("Product Name: ${order?.productName}")
//        Text("Product Id: ${order?.productId}")
//        Text("Quantity: ${order?.quantity}")

        Text(
            "Orders List",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, bottom = 20.dp),
            textAlign = TextAlign.Center
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 20.dp, end = 20.dp)
        ) {
            items(getOrdersList) { orders ->

                Text("Order Id: ${orders.orderId}")
                Text("Company Name: ${orders.companyName}")
                Text("Customer Id: ${orders.customerId}")
                Text("Customer Name: ${orders.customerName}")
                Text("Product Name: ${orders.productName}")
                Text("Product Id: ${orders.productId}")
                Text("Quantity: ${orders.quantity}")
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}
