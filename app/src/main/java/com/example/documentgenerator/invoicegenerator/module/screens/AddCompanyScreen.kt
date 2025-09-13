package com.example.documentgenerator.invoicegenerator.module.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Company
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.SetStatusBarColor
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.StatusBarTransparent
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
import kotlinx.coroutines.flow.firstOrNull
/*
//@Composable
//fun AddCompanyScreen (navController: NavController, companyDataViewModel: CompanyDataViewModel){
//    var companyName by remember { mutableStateOf("") }
//    var companyAddress by remember { mutableStateOf("") }
//    val selectedCompany by companyDataViewModel.companyData.collectAsState()
//    val isEditing = selectedCompany != null
//    var context = LocalContext.current
//    val hideKeyboard = LocalFocusManager.current
//    val parentNavController = rememberNavController()
//
//
//    // Pre-fill if editing
//    LaunchedEffect(selectedCompany) {
//        companyName= selectedCompany?.companyName ?: ""
//        companyAddress = selectedCompany?.companyAddress ?: ""
////        selectedCompany?.let {
////            companyName = it.companyName
////            companyAddress = it.companyAddress
////        }
//    }
//
//    BackHandler {
//        companyDataViewModel.updateSelectedCompany(null)
//        navController.popBackStack()
//    }
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Top,
//        modifier = Modifier.fillMaxSize(). padding(top = 50.dp).pointerInput(Unit){
//            detectTapGestures (onTap = {
//                hideKeyboard.clearFocus()
//            })
//        }
//    ) {
////        Text("Add Company Data", fontSize = 20.sp)
//        Text(
//            text = if (isEditing) "Edit Company Data" else "Add Company Data",
//            fontSize = 20.sp
//        )
//        OutlinedTextField(
//            value = companyName,
//            onValueChange = {
//                companyName=it
//
//            },
//            label = {
//                Text("Company Name")
//            },
//            modifier = Modifier.padding(top = 10.dp)
//
//        )
//        OutlinedTextField(value = companyAddress, onValueChange = {
//            companyAddress=it
//
//        }, label = {
//            Text("Company Address")
//        },
//            modifier = Modifier.padding(top = 10.dp))
//
//        Row (modifier = Modifier.fillMaxWidth().padding(top = 20.dp), horizontalArrangement = Arrangement.SpaceEvenly){
//
//        Button(onClick = {
//            if (companyName.isNotEmpty() && companyAddress.isNotEmpty()){
//                if (isEditing) {
//                    companyDataViewModel.updateCompanyData(
//                        companyId = selectedCompany!!.companyId,
//                        companyName = companyName,
//                        companyAddress = companyAddress
//                    )
//                } else {
//                    companyDataViewModel.insertCompanyData(
//                        companyName = companyName,
//                        companyAddress = companyAddress
//                    )
//                }
////                companyDataViewModel.insertCompanyData(companyName = companyName, companyAddress = companyAddress)
////                Toast.makeText(context, "Company add", Toast.LENGTH_SHORT).show()
//                // Clear shared data after action
//                companyDataViewModel.updateSelectedCompany(null)
//                navController.popBackStack()
//            }
//        }) {
//            Text(text = if (isEditing) "Update" else "Add")
////            Text(text = "Add")
//        }
////            Spacer(modifier = Modifier.width(20.dp))
//            Button(onClick = {
//                // Clear shared data after action
//                companyDataViewModel.updateSelectedCompany(null)
////                navController.navigate(NavigationRoutes.companiesScreen) {
////                    popUpTo(NavigationRoutes.AddCompanyScreen) { inclusive = true }
////                }
//                navController.popBackStack()
//            }) {
//                Text(text = "Back")
//            }
//        }
//    }
//}
*/
@Composable
fun AddCompanyScreen(
    navController: NavController,
    companyId: Int?,
    companyDataViewModel: CompanyDataViewModel
) {
//    val selectedCompany by companyDataViewModel.companyData.collectAsState()
//    val isEditing = selectedCompany != null
    val isEditing = companyId != null
    val context = LocalContext.current
    val hideKeyboard = LocalFocusManager.current

    var companyName by remember { mutableStateOf("") }
    var companyAddress by remember { mutableStateOf("") }
    var companyContactNumber by remember { mutableStateOf("") }

    // Load company by ID if editing
    val selectedCompany by produceState<Company?>(initialValue = null, companyId) {
        if (companyId != null) {
            value = companyDataViewModel.getCompanyById(companyId).firstOrNull()
        }
    }

//    val originalCompanyName = selectedCompany?.companyName ?: ""
//    val originalCompanyAddress = selectedCompany?.companyAddress ?: ""
//    val isValidInput =
//        companyName.isNotBlank() && companyAddress.isNotBlank() // check new inputs are not blank and ignore start or end white space
//    val isModifiedData =
//        companyName.trim() != originalCompanyName.trim() || companyAddress.trim() != originalCompanyAddress.trim() // compare original data and new inputs
//    val enableUpdateButton = if (isEditing) isValidInput && isModifiedData else isValidInput
//    SetStatusBarColor(color = colorResource(R.color.white), darkIcons = true)
//    StatusBarTransparent()

    // for update entry auto fill
    LaunchedEffect(key1 = selectedCompany?.companyId) {
        companyName = selectedCompany?.companyName ?: ""
        companyAddress = selectedCompany?.companyAddress ?: ""
        companyContactNumber = selectedCompany?.companyContactNumber?:""
    }

    BackHandler {
        companyDataViewModel.updateSelectedCompany(null)
//        navController.popBackStack()
        // Navigate to Company tab (index 3)
        navController.navigate(NavigationRoutes.homeScreen + "/3") {
//            popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
            popUpTo(0)
            launchSingleTop = true
        }
    }

    SetStatusBarColor(color = Color.White, darkIcons = true)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
//            .background(color = colorResource(R.color.main_color))
//            .padding(top = 50.dp, bottom = 30.dp)
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    hideKeyboard.clearFocus()
                })
            }
    ) {
        Text(
            text = if (isEditing) stringResource(R.string.edit_company_data) else stringResource(R.string.add_company_data),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
//            color = colorResource(R.color.text_color),
            modifier = Modifier.padding(top = 50.dp, bottom = 20.dp),
            textAlign = TextAlign.Center
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
//                .background(color = colorResource(R.color.background_color))
        ) {

            OutlinedTextField(
                value = companyName,
                onValueChange = { companyName = it },
                singleLine = true,
                label = {
                    Text(
                        stringResource(R.string.company_name),
//                        color = colorResource(R.color.text_color)
                    )
                },
//                colors = TextFieldDefaults.colors(
//                    focusedContainerColor = colorResource(R.color.background_color),
//                    unfocusedContainerColor = colorResource(R.color.main_color),
//                    focusedTextColor = colorResource(R.color.text_color),
//                    unfocusedTextColor = colorResource(R.color.text_color),
//                    unfocusedIndicatorColor = colorResource(R.color.main_color),
//                    focusedIndicatorColor = colorResource(R.color.main_color),
//                    cursorColor = colorResource(R.color.text_color)
//                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, start = 20.dp, end = 20.dp)
            )

            OutlinedTextField(
                value = companyAddress,
                onValueChange = { companyAddress = it },
                singleLine = true,
                label = {
                    Text(
                        stringResource(R.string.company_address),
//                        color = colorResource(R.color.text_color)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, start = 20.dp, end = 20.dp)
            )
            OutlinedTextField(
                value = companyContactNumber,
                onValueChange = { companyContactNumber = it },
                singleLine = true,
                label = {
                    Text(
                        stringResource(R.string.company_contact_number),
//                        color = colorResource(R.color.text_color)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, start = 20.dp, end = 20.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {
                        hideKeyboard.clearFocus()
                        if (companyName.isNotEmpty() && companyAddress.isNotEmpty() && companyContactNumber.isNotEmpty()) {
                            if (isEditing) {
                                selectedCompany?.let {
                                    companyDataViewModel.updateCompanyData(
                                        companyId = it.companyId,
                                        companyName = companyName,
                                        companyAddress = companyAddress,
                                        companyContactNumber = companyContactNumber
                                    )
                                }
                            } else {
                                companyDataViewModel.insertCompanyData(companyName, companyAddress, companyContactNumber)
                            }
//                    if (isEditing) {
//                        companyDataViewModel.updateCompanyData(
//                            companyId = selectedCompany!!.companyId,
//                            companyName = companyName,
//                            companyAddress = companyAddress
//                        )
//                    } else {
//                        companyDataViewModel.insertCompanyData(
//                            companyName = companyName,
//                            companyAddress = companyAddress
//                        )
//                    }

                            companyDataViewModel.updateSelectedCompany(null)
                            navController.navigate(NavigationRoutes.homeScreen + "/3") {
//                        popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                                popUpTo(0)
                                launchSingleTop = true
                            }
//                    navController.popBackStack()
                        }
                    },
                    enabled = if (companyName.isNotBlank() && companyAddress.isNotBlank()) true else false
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = colorResource(R.color.main_color),
//                        contentColor = colorResource(R.color.text_color),
//                    )
                ) {
                    Text(text = if (isEditing) stringResource(R.string.update) else stringResource(R.string.add))
                }
                if (isEditing) {
                    Button(
                        onClick = {
                            hideKeyboard.clearFocus()
                            companyDataViewModel.updateSelectedCompany(null)
                            selectedCompany?.let { companyDataViewModel.deleteItemRow(it.companyId) }
                            navController.navigate(NavigationRoutes.homeScreen + "/3") {
//                    popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                                popUpTo(0)
                                launchSingleTop = true
                            }
//                navController.popBackStack()
                        },
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = colorResource(R.color.delete_button_color),
//                            contentColor = colorResource(R.color.text_color),
//                        )
                    ) {
                        Text(text = stringResource(R.string.delete))
                    }
                }
            }
        }
    }
}
