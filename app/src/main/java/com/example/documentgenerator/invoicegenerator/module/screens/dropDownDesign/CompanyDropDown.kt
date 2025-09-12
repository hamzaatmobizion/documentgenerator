package com.example.documentgenerator.invoicegenerator.module.screens.dropDownDesign

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun CompanyDropDown(
//    selectedCompanyName: String,
//    onCompanySelected: (String) -> Unit,
//    companyDataViewModel: CompanyDataViewModel = viewModel(),
//
//) {
//    val companyList by companyDataViewModel.getAllCompanies()
//        .collectAsStateWithLifecycle(emptyList())
//
////    var expand by remember { mutableStateOf(false) }
//    val hideKeyboard = LocalFocusManager.current
//    var expanded by remember { mutableStateOf(false) }
//    var searchQuery by remember { mutableStateOf("") }
//
//    val filteredList = remember(searchQuery, companyList) {
//        if (searchQuery.isBlank()) companyList
//        else companyList.filter {
//            it.companyName.contains(searchQuery, ignoreCase = true) ||
//                    it.companyAddress.contains(searchQuery, ignoreCase = true)
//        }
//    }
//    ExposedDropdownMenuBox(
//        expanded = expanded,
//        onExpandedChange = { expanded = !expanded }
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
//                    text = selectedCompanyName,
//                    fontSize = 16.sp
//                )
//                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
//            }
//        }
//
////        ExposedDropdownMenu(
////            expanded = expand,
////            onDismissRequest = { expand = false },
////            modifier = Modifier.height(300.dp)
////        )
//        DropdownMenu(
//            expanded = expanded,
//            onDismissRequest = {
//                expanded = false
//                searchQuery = ""
//            },
//            modifier = Modifier
//                .fillMaxSize()
////                .heightIn(max = 300.dp)
//        ) {
//            // Search field INSIDE dropdown
//            OutlinedTextField(
//                value = searchQuery,
//                onValueChange = {
//                    searchQuery = it
//                },
//                label = { Text("Company") }, placeholder = { Text("Search company...") },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(8.dp),
//                singleLine = true,
//                readOnly = false
//            )
//            if (filteredList.isEmpty()) {
//                DropdownMenuItem(
//                    text = { Text("No company found") },
//                    onClick = {},
//                    enabled = false
//                )
//            } else {
//                filteredList.forEach { company ->
//                    DropdownMenuItem(
//                        text = {
//                            Column {
//                                Text(
//                                    text = stringResource(R.string.company_name_) + company.companyName,
//                                    fontWeight = FontWeight.Bold, maxLines = 1
//                                )
//                                Text(
//                                    text = stringResource(R.string.company_address_) + company.companyAddress,
//                                    fontSize = 12.sp,
//                                    color = Color.Gray,
//                                    maxLines = 1
//                                )
//                            }
//                        },
//                        onClick = {
//                            onCompanySelected(company.companyName)
//                            searchQuery = ""
//                            expanded = false
//                        }
//                    )
//                }
//            }
//        }
//    }
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompanyDropDown(
    selectedCompanyName: String,
//    onCompanySelected: (String) -> Unit,
    onCompanySelected: (String, String, String) -> Unit,
    companyDataViewModel: CompanyDataViewModel = viewModel()
) {
    val customerList by companyDataViewModel.getAllCompanies()
        .collectAsStateWithLifecycle(emptyList())
    var expanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredList = remember(searchQuery, customerList) {
        if (searchQuery.isBlank()) customerList
        else customerList.filter {
            it.companyName.contains(searchQuery, ignoreCase = true) ||
                    it.companyAddress.contains(searchQuery, ignoreCase = true)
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
        OutlinedTextField(
            value = selectedCompanyName,
            onValueChange = {},
            readOnly = true,
            label = { Text("Select Company") },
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
                label = { Text("Search company") },
                placeholder ={ Text("Search company...") } ,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                singleLine = true,
                readOnly = false
            )

            if (filteredList.isEmpty()) {
                DropdownMenuItem(
                    text = { Text("No company found") },
                    onClick = {},
                    enabled = false
                )
            } else {
                filteredList.forEach { company ->
                    DropdownMenuItem(
                        text = {
                            Column {
                                Text(
                                    stringResource(R.string.company_name_) + company.companyName,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                                Text(
                                    stringResource(R.string.company_address_) + company.companyAddress,
                                    maxLines = 1,
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                            }
                        },
                        onClick = {
//                            onCompanySelected(company.companyName)
                            onCompanySelected(company.companyName, company.companyAddress, company.companyAddress)
                            searchQuery = ""
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}