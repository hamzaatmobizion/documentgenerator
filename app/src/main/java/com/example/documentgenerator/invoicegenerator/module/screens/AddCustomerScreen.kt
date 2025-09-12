package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.SetStatusBarColor
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel
import kotlinx.coroutines.flow.firstOrNull


@Composable
fun AddCustomerScreen(
    navController: NavController,
    customerId: Int?,
    customerDataViewModel: CustomerDataViewModel
) {
    var customerName by remember { mutableStateOf("") }
    var customerAddress by remember { mutableStateOf("") }
    var customerContactNumber by remember { mutableStateOf("") }
    var context = LocalContext.current
    val hideKeyboard = LocalFocusManager.current
//    val selectedCustomer by customerDataViewModel.customerData.collectAsState()
//    val isEditing = selectedCustomer !=null
    val isEditing = customerId != null
// Load company by ID if editing
    val selectedCustomer by produceState<Customer?>(initialValue = null, customerId) {
        if (customerId != null) {
            value = customerDataViewModel.getCustomerById(customerId).firstOrNull()
        }
    }
    SetStatusBarColor(color = Color.White, darkIcons = true)
    BackHandler {
        customerDataViewModel.updateSelectedCustomer(null)
        // Navigate to bottom bar Customer tab (index 2)
        navController.navigate(NavigationRoutes.homeScreen + "/2") {
//            popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
            popUpTo(0)
            launchSingleTop = true
        }
//        navController.popBackStack()
    }

    // auto fill previous values for editing
    LaunchedEffect(key1 = selectedCustomer?.customerId) {
        if (selectedCustomer != null) {
            customerName = selectedCustomer!!.customerName
            customerAddress = selectedCustomer!!.customerAddress
            customerContactNumber = selectedCustomer!!.customerContactNumber.toString()
        } else {
            customerName = ""
            customerAddress = ""
            customerContactNumber = ""
        }
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
//            .background(color = colorResource(R.color.main_color))
//            .padding(top = 50.dp)
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    hideKeyboard.clearFocus()
                })
            }
    ) {
        Text(
            text = if (isEditing) stringResource(R.string.edit_customer_data) else stringResource(R.string.add_customer_data),
//            color = colorResource(R.color.text_color),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(top = 50.dp, bottom = 20.dp)
                .fillMaxWidth(),
//                .background(color = colorResource(R.color.main_color)),
            textAlign = TextAlign.Center
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
//                .background(color = colorResource(R.color.background_color))
        ) {

            OutlinedTextField(
                value = customerName,
                onValueChange = {
                    customerName = it

                },
                label = {
                    Text(
                        stringResource(R.string.customer_name),
//                        color = colorResource(R.color.text_color)
                    )
                },
//                colors = TextFieldDefaults.colors(
//                    focusedContainerColor = colorResource(R.color.background_color),
//                    unfocusedContainerColor = colorResource(R.color.main_color),
//                    focusedTextColor = colorResource(R.color.text_color),
//                    unfocusedTextColor = colorResource(R.color.text_color),
//                    focusedIndicatorColor = colorResource(R.color.main_color),
//                    unfocusedIndicatorColor = colorResource(R.color.main_color),
//                    cursorColor = colorResource(R.color.text_color)
//                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, start = 20.dp, end = 20.dp), maxLines = 1

            )
            OutlinedTextField(
                value = customerAddress, onValueChange = {
                    customerAddress = it

                },
                label = {
                    Text(
                        stringResource(R.string.customer_address),
//                        color = colorResource(R.color.text_color)
                    )
                },
//                colors = TextFieldDefaults.colors(
//                    focusedContainerColor = colorResource(R.color.background_color),
//                    unfocusedContainerColor = colorResource(R.color.main_color),
//                    focusedTextColor = colorResource(R.color.text_color),
//                    unfocusedTextColor = colorResource(R.color.text_color),
//                    focusedIndicatorColor = colorResource(R.color.main_color),
//                    unfocusedIndicatorColor = colorResource(R.color.main_color),
//                    cursorColor = colorResource(R.color.text_color),
//
//                    ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, start = 20.dp, end = 20.dp), maxLines = 1
            )
            OutlinedTextField(
                value = customerContactNumber,
                onValueChange = {
                    customerContactNumber = it

                },
                label = {
                    Text(
                        stringResource(R.string.customer_contact_number),
//                        color = colorResource(R.color.text_color)
                    )
                },
//                colors = TextFieldDefaults.colors(
//                    focusedContainerColor = colorResource(R.color.background_color),
//                    unfocusedContainerColor = colorResource(R.color.main_color),
//                    focusedTextColor = colorResource(R.color.text_color),
//                    unfocusedTextColor = colorResource(R.color.text_color),
//                    focusedIndicatorColor = colorResource(R.color.main_color),
//                    unfocusedIndicatorColor = colorResource(R.color.main_color),
//                    cursorColor = colorResource(R.color.text_color)
//                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, start = 20.dp, end = 20.dp),
                placeholder = {
                    Text("e.g. 03123456789", color = Color.LightGray)
                },
                maxLines = 1,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
            )


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp), horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    onClick = {
                        hideKeyboard.clearFocus()
                        if (customerName.isNotEmpty() && customerAddress.isNotEmpty() && customerContactNumber.isNotEmpty()) {
                            if (isEditing) {
                                selectedCustomer?.let {
                                    customerDataViewModel.updateCustomerData(
                                        customerId = it.customerId,
                                        customerName = customerName,
                                        customerAddress = customerAddress,
                                        customerContactNumber = customerContactNumber
                                    )
                                }
//                        customerDataViewModel.updateCustomerData(
//                            customerId = selectedCustomer!!.customerId,
//                            customerName = customerName,
//                            customerAddress = customerAddress,
//                            customerContactNumber = customerContactNumber.toLong()
//                        )
                            } else {
                                customerDataViewModel.insertCustomerData(
                                    customerName = customerName,
                                    customerAddress = customerAddress,
                                    customerContactNumber = customerContactNumber
                                )
                            }
//                    Toast.makeText(context, "Customer add", Toast.LENGTH_SHORT).show()
                            customerDataViewModel.updateSelectedCustomer(null)
                            // navigate to customer tab on bottom bar which index is 2
                            navController.navigate(NavigationRoutes.homeScreen + "/2") {
//                        popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                                popUpTo(0)
                                launchSingleTop = true
                            }
//                    navController.popBackStack()
                        }
                    },
                    enabled = if (customerName.isNotBlank() && customerAddress.isNotBlank() && customerContactNumber.isNotBlank()) true else false
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = colorResource(R.color.main_color),
//                        contentColor = colorResource(R.color.text_color)
//                    )
                ) {
//                Text(text = "Add")
                    Text(text = if (isEditing) stringResource(R.string.update) else stringResource(R.string.add))
                }
//            Spacer(modifier = Modifier.width(20.dp))
                if (isEditing) {
                    Button(
                        onClick = {
                            hideKeyboard.clearFocus()
                            customerDataViewModel.updateSelectedCustomer(null)
                            selectedCustomer?.let { customerDataViewModel.deleteByCustomerId(it.customerId) }
                            // navigate to customer tab on bottom bar which index is 2
                            navController.navigate(NavigationRoutes.homeScreen + "/2") {
//                    popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                                popUpTo(0)
                                launchSingleTop = true
                            }
//                navController.popBackStack()
                        },
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = colorResource(R.color.delete_button_color),
//                            contentColor = colorResource(R.color.text_color)
//                        )
                    ) {
                        Text(text = stringResource(R.string.delete))
                    }
                }
            }
        }
    }
}