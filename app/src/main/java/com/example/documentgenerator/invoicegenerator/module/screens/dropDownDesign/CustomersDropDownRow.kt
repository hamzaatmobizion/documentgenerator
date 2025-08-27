package com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.CustomersRowDesign
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel

@Composable
fun CustomersDropDownRow(customerDataViewModel: CustomerDataViewModel = viewModel(), setSelectedCustomerName:(String)->Unit) {
    val customersList by customerDataViewModel.getAllCustomers()
        .collectAsStateWithLifecycle(emptyList())
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)
//        .background(color = colorResource(R.color.background_color))
        .padding(10.dp)) {
        LazyColumn {
            items(customersList) { customers ->
                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp))
                CustomersRowDesign(
                    customerName = customers.customerName,
                    customerAddress = customers.customerAddress,
                    customerContactNumber = customers.customerContactNumber,
                    onClick = {
                        setSelectedCustomerName(customers.customerName)
                    })
            }
        }
    }
}