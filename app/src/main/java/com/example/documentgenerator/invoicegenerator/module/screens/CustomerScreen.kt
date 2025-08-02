package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import com.example.documentgenerator.invoicegenerator.module.dataclasses.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.dataclasses.ProductDataViewModel

@Composable
fun CustomerScreen(modifier: Modifier, customerDataViewModel: CustomerDataViewModel){
    val customer = Customer(1, "Ali", "punjab, pakistan", 1234567890)
    LaunchedEffect(Unit) {
        customerDataViewModel.updateCustomerData(customer)
        customerDataViewModel.insertCustomerData(customerName = customer.customerName, customerAddress = customer.customerAddress, customerContactNumber = customer.customerContactNumber)
    }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ){

    Text("Customer Screen", fontSize = 20.sp)
    Text("Customer Id: ${customer.customerId}")
    Text("Customer Name: ${customer.customerName}")
    Text("Customer Address: ${customer.customerAddress}")
    Text("Customer ContactNumber: ${customer.customerContactNumber} ")
    }

}