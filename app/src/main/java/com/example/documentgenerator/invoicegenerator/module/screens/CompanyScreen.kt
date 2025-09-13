package com.example.documentgenerator.invoicegenerator.module.screens

import android.annotation.SuppressLint
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.SideEffect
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
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Company
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.CompaniesRowDesign
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.SetStatusBarColor
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.StatusBarTransparent
import com.google.accompanist.systemuicontroller.rememberSystemUiController


@SuppressLint("SuspiciousIndentation")
@Composable
fun CompanyScreen(
    navController: NavController,
    parentNavController: NavController, // <-- Add this
    modifier: Modifier,
    companyDataViewModel: CompanyDataViewModel = viewModel()
) {
//    val companyList by companyDataViewModel.companyList.collectAsState()

    val companyName = "Sonata"
    val companyAddress = "Punjab, Pakistan"
    val companyId = 10

    val updatedCompanyName = "Update_Sonata"
    val updatedCompanyAddress = "Update_punjab, Pakistan"
    val companyById by companyDataViewModel.getCompanyById(companyID = 15)
        .collectAsState(initial = null)


    val companiesList by companyDataViewModel.getAllCompanies().collectAsStateWithLifecycle(
        emptyList()
    ) // show all list
    val hideKeyboard = LocalFocusManager.current
    var searchQuery by remember { mutableStateOf("") }
    val filterList = remember(searchQuery, companiesList) {
        if (searchQuery.isBlank()) companiesList
        else{
            companiesList.filter {
                it.companyName.contains(searchQuery, ignoreCase = true)||
                        it.companyAddress.contains(searchQuery, ignoreCase = true )||
                        it.companyContactNumber.contains(searchQuery, ignoreCase = true)
            }
        }
    }
//    val navController= rememberNavController()


//    val company = Company(companyName = companyName, companyAddress = companyAddress)
//    LaunchedEffect(Unit) {
//        companyDataViewModel.updateCompanyData(company) // working without Dao


//        companyDataViewModel.insertCompanyData(company.companyName, company.companyAddress)// working from DAO

//        companyDataViewModel.deleteCompanyData(companyId = 51,company.companyName, company.companyAddress)
//    companyDataViewModel.deleteByCompanyName("Hyundai") //correct working from DAO


//    }
    SetStatusBarColor(color = Color.White, darkIcons = true)
    BackHandler (enabled = searchQuery.isNotBlank()){
        searchQuery = ""
        hideKeyboard.clearFocus()
    }
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .pointerInput(Unit){
                detectTapGestures(onTap = {
                    hideKeyboard.clearFocus()
                })
            }
//            .background(color = colorResource(R.color.main_color))
    ) {
//        Text("Company Screen", fontSize = 20.sp)
//    Text("Company Name: ${company.companyName}")
//    Text("Company Address: ${company.companyAddress}")

//    Text("Company Id: ${company.companyId}")

//        Text(
//            stringResource(R.string.companies_list),
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold,
////            color = colorResource(R.color.text_color),
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(top = 20.dp, bottom = 20.dp),
//            textAlign = TextAlign.Center
//        )
        OutlinedTextField(value = searchQuery,
            onValueChange = {searchQuery=it},
            singleLine = true,
            readOnly = false,
            label = { Text("Search company") },
            placeholder = { Text("Search company...") },
            trailingIcon = {
                if (filterList.isEmpty() && searchQuery.isNotEmpty()){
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
                        Icon(Icons.Filled.Search, contentDescription = "search_button")
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, end = 15.dp, top = 10.dp, bottom = 10.dp)
        )
        if (filterList.isEmpty() && searchQuery.isNotBlank()){
            Text("No company found")
        }
        else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
//                .background(color = colorResource(R.color.main_color))
//                .clip(shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
//                .background(color = colorResource(R.color.background_color))
                    .padding(start = 14.dp, end = 14.dp)
//                .fillMaxSize()
//                .background(color = colorResource(R.color.background_color))
//                .padding(start = 10.dp, end = 10.dp)
            ) {
//            items(companiesList.reversed()) { companies ->
                items(filterList.reversed()) { companies ->
//                Text("Company ID: ${companies.companyId}")
//                Text("Company Name: ${companies.companyName}", maxLines = 1)
                    Spacer(modifier = Modifier.height(5.dp))
                    CompaniesRowDesign(
                        companyName = companies.companyName,
                        companyAddress = companies.companyAddress,
                        companyContactNumber = companies.companyContactNumber,
                        onClick = {
                            parentNavController.navigate(NavigationRoutes.AddCompanyScreen + "/${companies.companyId}")
                        }
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    /*
                Text(
                    buildAnnotatedString {
                        withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)) {
                            append("Company Name: ")
                        }
                        append(companies.companyName)
                    },
                    maxLines = 1
                )
                Text(buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.SemiBold)){
                        append("Company Address: ")
                    }
                    append(companies.companyAddress)
                },
                    maxLines = 1)
//                Text("Company Address: ${companies.companyAddress}", maxLines = 1)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 5.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {

                    Button(
                        onClick = {
                            companyDataViewModel.deleteItemRow(companies.companyId)
                        }, colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red, contentColor = Color.White,
                        )
                    ) { Text("Delete") }

                    Button(onClick = {

                        parentNavController.navigate(NavigationRoutes.AddCompanyScreen+"/${companies.companyId}")


//                        companyDataViewModel.updateSelectedCompany(companies)
//                        parentNavController.navigate(NavigationRoutes.AddCompanyScreen) // <-- Use the parent!

//                        navController.navigate(NavigationRoutes.AddCompanyScreen)
                    }) {
                        Text(text = "Edit")
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                 */
                }
            }
        }
    }
}