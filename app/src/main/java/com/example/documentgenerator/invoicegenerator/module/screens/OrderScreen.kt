package com.example.documentgenerator.invoicegenerator.module.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.example.documentgenerator.invoicegenerator.module.dataclasses.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.dataclasses.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Order
import com.example.documentgenerator.invoicegenerator.module.dataclasses.ProductDataViewModel

@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun OrderScreen(
    modifier: Modifier,
    customerDataViewModel: CustomerDataViewModel,
    companyDataViewModel: CompanyDataViewModel,
    productDataViewModel: ProductDataViewModel
) {
    val customer = customerDataViewModel.customerData.collectAsState().value
    val company = companyDataViewModel.companyData.collectAsState().value
    val product = productDataViewModel.productData.collectAsState().value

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
    } else null

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        Text("Order Screen", fontSize = 20.sp)
        Text("Order Id: ${order?.orderId}")
        Text("Company Name: ${order?.companyName}")
        Text("Customer Id: ${order?.customerId}")
        Text("Customer Name: ${order?.customerName}")
        Text("Product Name: ${order?.productName}")
        Text("Product Id: ${order?.productId}")
        Text("Quantity: ${order?.quantity}")
    }
}
