package com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.CustomersRowDesign
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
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

// ------------> without searchbox of customers

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun CustomerDropDown(
//    selectedCustomerName: String,
//    onCustomerSelected: (String) -> Unit,
//    customerDataViewModel: CustomerDataViewModel = viewModel()
//) {
//    val customerList by customerDataViewModel.getAllCustomers()
//        .collectAsStateWithLifecycle(emptyList())
//    var expanded by remember { mutableStateOf(false) }
//    val hideKeyboard = LocalFocusManager.current
//
//    ExposedDropdownMenuBox(
//        expanded = expanded,
//        onExpandedChange = { expanded = !expanded },
//    ) {
//        hideKeyboard.clearFocus()
//        Box(
//            modifier = Modifier
//                .menuAnchor()
//                .fillMaxWidth()
//                .padding(top = 10.dp)
//                .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
//                .clickable { expanded = true }
//                .padding(16.dp)
//        ) {
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween,
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                Text(
//                    text = selectedCustomerName,
//                    fontSize = 16.sp,
//                    maxLines = 1
//                )
//                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
//            }
//        }
//
//        ExposedDropdownMenu(
//            expanded = expanded,
//            onDismissRequest = { expanded = false },
//            modifier = Modifier.height(300.dp)
//        )
////        OutlinedTextField(
////            value = selectedCustomerName,
////            onValueChange = {},
////            readOnly = true,
////            label = { Text("Customer") },
////            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
////            modifier = Modifier
////                .menuAnchor() // Important for anchoring the dropdown
////                .fillMaxWidth()
////        )
////
////        ExposedDropdownMenu(
////            expanded = expanded,
////            onDismissRequest = { expanded = false },
////            modifier = Modifier.height(300.dp)
////        )
//        {
//            customerList.reversed().forEach { customer ->
//                DropdownMenuItem(
//                    text = {
//                        Column {
//                            Spacer(modifier = Modifier
//                                .height(10.dp)
//                                .fillMaxWidth())
//                            Text(
//                                stringResource(R.string.customer_name_) + customer.customerName,
//                                fontWeight = FontWeight.Bold,
//                                maxLines = 1
//                            )
//                            Text(
//                                stringResource(R.string.customer_address_) + customer.customerAddress,
//                                maxLines = 1,
//                                fontSize = 12.sp,
//                                color = Color.Gray
//                            )
//                            Text(
//                                stringResource(R.string.contact_number_) + customer.customerContactNumber,
//                                fontSize = 12.sp,
//                                color = Color.Gray
//                            )
//                        }
//                    },
//                    onClick = {
//                        onCustomerSelected(customer.customerName)
//                        expanded = false
//                    }
//                )
//            }
//        }
//    }
//}


//---------> with searchbox inside and outside but not a good way

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun CustomerDropDown(
//    selectedCustomerName: String,
//    onCustomerSelected: (String) -> Unit,
//    customerDataViewModel: CustomerDataViewModel = viewModel()
//) {
//    val customerList by customerDataViewModel.getAllCustomers()
//        .collectAsStateWithLifecycle(emptyList())
//
//    var expanded by remember { mutableStateOf(false) }
//    var searchQuery by remember { mutableStateOf("") }
//    var isUserTyping by remember { mutableStateOf(false) }
//
//    val interactionSource = remember { MutableInteractionSource() }
//    val focusRequester = remember { FocusRequester() }
//
//    val hideKeyboard = LocalFocusManager.current
//
//    val filteredList = remember(searchQuery, customerList) {
//        if (searchQuery.isBlank()) {
//            customerList
//        } else {
//            customerList.filter {
//                it.customerName.contains(searchQuery, ignoreCase = true) ||
//                        it.customerAddress.contains(searchQuery, ignoreCase = true) ||
//                        it.customerContactNumber.contains(searchQuery, ignoreCase = true)
//            }
//        }
//    }
////    LaunchedEffect(isFocused) {
////        if (isFocused && !isUserTyping) {
////            // Clear the field as soon as it gets focus and user hasn't typed yet
////            searchQuery = ""
////            isUserTyping = true
////            expanded = true
////        }
////    }
//
//    ExposedDropdownMenuBox(
//        expanded = expanded,
//        onExpandedChange = {
//            expanded = !expanded
//            if (expanded && !isUserTyping) {
//                searchQuery = ""
//                isUserTyping = true
//                focusRequester.requestFocus()
//            }
//        }
//
//    )
//    {
//
//        OutlinedTextField(
//            value = if (isUserTyping) searchQuery else selectedCustomerName,
//            onValueChange = {
//                searchQuery = it
//                isUserTyping = true
//                expanded = true
//            },
//            label = { Text("Search Customer") },
//            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
//            modifier = Modifier
//                .menuAnchor()
//                .fillMaxWidth()
//                .padding(top = 10.dp)
//                .focusRequester(focusRequester),
//            singleLine = true,
//            interactionSource = interactionSource
//        )
//
//
//        ExposedDropdownMenu(
//            expanded = expanded,
//            onDismissRequest = {
//                expanded = false
//                hideKeyboard.clearFocus()
//                if (searchQuery.isBlank()) {
//                    isUserTyping = false
//                }
//            }
//            ,
//            modifier = Modifier.height(300.dp)
//        )
//        {
//            OutlinedTextField(
//                value = if (isUserTyping) searchQuery else selectedCustomerName,
//                onValueChange = {
//                    searchQuery = it
//                    isUserTyping = true
//                    expanded = true
//                },
//                label = { Text("Search Customer") },
//                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
//                modifier = Modifier
//                    .menuAnchor()
//                    .fillMaxWidth()
//                    .padding(top = 10.dp)
//                    .focusRequester(focusRequester),
//                singleLine = true,
//                interactionSource = interactionSource
//            )
//            if (filteredList.isEmpty()) {
//                DropdownMenuItem(
//                    text = { Text("No customers found") },
//                    onClick = {},
//                    enabled = false
//                )
//            } else {
//                filteredList.reversed().forEach { customer ->
//                    DropdownMenuItem(
//                        text = {
//                            Column {
//                                Spacer(modifier = Modifier
//                                    .height(10.dp)
//                                    .fillMaxWidth())
//                                Text(
//                                    stringResource(R.string.customer_name_) + customer.customerName,
//                                    fontWeight = FontWeight.Bold,
//                                    maxLines = 1
//                                )
//                                Text(
//                                    stringResource(R.string.customer_address_) + customer.customerAddress,
//                                    maxLines = 1,
//                                    fontSize = 12.sp,
//                                    color = Color.Gray
//                                )
//                                Text(
//                                    stringResource(R.string.contact_number_) + customer.customerContactNumber,
//                                    fontSize = 12.sp,
//                                    color = Color.Gray
//                                )
//                            }
//                        },
//                        onClick = {
//                            onCustomerSelected(customer.customerName)
//                            searchQuery = customer.customerName
//                            isUserTyping = false
//                            expanded = false
//                            hideKeyboard.clearFocus()
//                        }
//                    )
//                }
//            }
//        }
//    }
//}


//--------> working correct with search
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerDropDown(
    selectedCustomerName: String,
//    onCustomerSelected: (String) -> Unit,
    onCustomerSelected: (String, String, String) -> Unit,
    customerDataViewModel: CustomerDataViewModel = viewModel()
) {
    val customerList by customerDataViewModel.getAllCustomers()
        .collectAsStateWithLifecycle(emptyList())
    var expanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredList = remember(searchQuery, customerList) {
        if (searchQuery.isBlank()) customerList
        else customerList.filter {
            it.customerName.contains(searchQuery, ignoreCase = true) ||
                    it.customerAddress.contains(searchQuery, ignoreCase = true) ||
                    it.customerContactNumber.contains(searchQuery, ignoreCase = true)
        }
    }
    val interactionSource = remember { MutableInteractionSource() }

    // Used to detect actual clicks
    val isPressed = interactionSource.collectIsPressedAsState().value

    // When text field is pressed and menu is not expanded, open it
    LaunchedEffect(isPressed) {
        if (isPressed && !expanded) {
            expanded = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
//            .padding(vertical = 8.dp)
    ) {
//        OutlinedTextField(
//            value = selectedCustomerName,
//            onValueChange = {},
//            readOnly = true,
//            label = { Text("Select Customer") },
//            trailingIcon = {
//                Icon(
//                    imageVector = if (!expanded) Icons.Default.ArrowDropDown else Icons.Default.ArrowDropUp,
//                    contentDescription = null,
//                    modifier = Modifier.clickable { expanded = !expanded }
//                )
//            },
//            modifier = Modifier
//                .fillMaxWidth()
//                .clickable { expanded = true}
//        )
        OutlinedTextField(
            value = selectedCustomerName,
            onValueChange = {},
            readOnly = true,
            label = { Text("Select Customer") },
            trailingIcon = {
                Icon(
                    imageVector = if (!expanded) Icons.Default.ArrowDropDown else Icons.Default.ArrowDropUp,
                    contentDescription = null,
                    modifier = Modifier.clickable { expanded = !expanded }
                )
            },
            modifier = Modifier
                .fillMaxWidth(),
            interactionSource = interactionSource
        )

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
                label = { Text("Search customer") },
                placeholder ={ Text("Search customer...") } ,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                singleLine = true,
                readOnly = false
            )

            if (filteredList.isEmpty()) {
                DropdownMenuItem(
                    text = { Text("No customer found") },
                    onClick = {},
                    enabled = false
                )
            } else {
                filteredList.forEach { customer ->
                    DropdownMenuItem(
                        text = {
                            Column {
                                Text(
                                    stringResource(R.string.customer_name_) + customer.customerName,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                                Text(
                                    stringResource(R.string.customer_address_) + customer.customerAddress,
                                    maxLines = 1,
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                                Text(
                                    stringResource(R.string.contact_number_) + customer.customerContactNumber,
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                            }
                        },
                        onClick = {
                            onCustomerSelected(customer.customerName, customer.customerAddress, customer.customerContactNumber)
                            searchQuery = ""
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}