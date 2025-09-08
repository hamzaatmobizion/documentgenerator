package com.example.documentgenerator.invoicegenerator.module.screens

import android.annotation.SuppressLint
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.CustomersRowDesign
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.SetStatusBarColor
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel

@SuppressLint("SuspiciousIndentation")
@Composable
fun CustomerScreen(
    navController: NavController,
    parentNavController: NavController, // <-- Add this
    modifier: Modifier,
    customerDataViewModel: CustomerDataViewModel
) {
    val customer = Customer(1, "Ahmed", "punjab, pakistan", "12345678900000")

    val updatedCustomer = Customer(
        customerName = "Updated_Ahmed",
        customerAddress = "updated_punjab, Pakistan",
        customerContactNumber = "784623237832"
    )
    val customersList by customerDataViewModel.getAllCustomers()
        .collectAsStateWithLifecycle(emptyList())
    val hideKeyboard = LocalFocusManager.current
    var searchQuery by remember { mutableStateOf("") }
    val filterList = remember(searchQuery, customersList) {
        if (searchQuery.isBlank()) customersList
        else {
            customersList.filter {
                it.customerName.contains(searchQuery, ignoreCase = true)||
                        it.customerAddress.contains(searchQuery, ignoreCase = true)||
                        it.customerContactNumber.contains(searchQuery, ignoreCase = true)
            }
        }
    }
//    LaunchedEffect(Unit) {
//        customerDataViewModel.updateCustomerData(customer)
//    customerDataViewModel.insertCustomerData(
//        customerName = customer.customerName,
//        customerAddress = customer.customerAddress,
//        customerContactNumber = customer.customerContactNumber
//    ) // correct working

//    customerDataViewModel.deleteByCustomerId(customerId = 5) // correct working
//    }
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

//        Text("Customer Screen", fontSize = 20.sp)
//        Text("Customer Id: ${customer.customerId}")
//        Text("Customer Name: ${customer.customerName}")
//        Text("Customer Address: ${customer.customerAddress}")
//        Text("Customer ContactNumber: ${customer.customerContactNumber} ")


//        Text(
//            stringResource(R.string.customers_list),
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold,
////            color = colorResource(R.color.text_color),
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(top = 20.dp, bottom = 20.dp),
//            textAlign = TextAlign.Center
//        )
        OutlinedTextField(value = searchQuery,
            onValueChange = {searchQuery = it},
            singleLine = true,
            readOnly = false,
            label = {
                Text("Search customer")
            },
            placeholder = { Text("Search customer...") },
            trailingIcon = {
                if (searchQuery.isNotBlank() && filterList.isEmpty()){
                    IconButton(onClick = {
                        searchQuery = ""
                        hideKeyboard.clearFocus()
                    }) {
                        Icon(Icons.Filled.Close, contentDescription = "clear_search_text")
                    }
                }else{
                    IconButton(onClick = {
                        hideKeyboard.clearFocus()
                    }) {
                        Icon(Icons.Filled.Search, contentDescription = "search_text")
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, end = 15.dp, top = 10.dp, bottom = 10.dp)
        )
        if (filterList.isEmpty() && searchQuery.isNotBlank()){
            Text("No customer found")
        }
        else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
//                .background(color = colorResource(R.color.main_color))
//                .clip(shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
//                .background(color = colorResource(R.color.background_color))
                    .padding(start = 10.dp, end = 10.dp)
//                .fillMaxSize()
//                .background(color = colorResource(R.color.background_color))
//                .padding(start = 10.dp, end = 10.dp)
            ) {
                items(filterList.reversed()) { customers ->
//                items(customersList.reversed()) { customers ->
                    Spacer(modifier = Modifier.height(5.dp))
                    CustomersRowDesign(
                        customerName = customers.customerName,
                        customerAddress = customers.customerAddress,
                        customerContactNumber = customers.customerContactNumber,
                        onClick = {
                            parentNavController.navigate(NavigationRoutes.AddCustomerScreen + "/${customers.customerId}")
                        }
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    /*
    //                Text("Customer ID: ${customers.customerId}")
    //                Text("Customer Name: ${customers.customerName}")
                    Text(buildAnnotatedString { withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)){
                        append("Customer Name: ")
                    }
                    append(customers.customerName)},
                      maxLines = 1
                    )
    //                Text("Customer Address: ${customers.customerAddress}")
                    Text(buildAnnotatedString { withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)) {
                        append("Customer Address: ")
                    }
                    append(customers.customerAddress)},
                        maxLines = 1
                    )
    //                Text("Customer Contact Number: ${customers.customerContactNumber}")
                    Text(buildAnnotatedString { withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)){
                        append("Contact Number: ")
                    }
                    append(customers.customerContactNumber)},
                        maxLines = 1)

                    Row (modifier = Modifier.fillMaxWidth().padding(top = 5.dp), horizontalArrangement = Arrangement.SpaceEvenly){
                        Button(onClick = {
                            customerDataViewModel.deleteByCustomerId(customers.customerId)
                        }, colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red, contentColor = Color.White,
                        )) {
                            Text("Delete")
                        }
                        Button(onClick = {
    //                        customerDataViewModel.updateCustomerData(customers.customerId,customerName = updatedCustomer.customerName, customerAddress = updatedCustomer.customerAddress, customerContactNumber = updatedCustomer.customerContactNumber)
                            customerDataViewModel.updateSelectedCustomer(customers)
                            parentNavController.navigate(NavigationRoutes.AddCustomerScreen+"/${customers.customerId}")
                        }) { Text("Edit") }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    */
                }
            }
        }
    }

}