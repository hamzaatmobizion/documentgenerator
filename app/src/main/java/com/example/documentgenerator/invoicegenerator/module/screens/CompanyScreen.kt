package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.documentgenerator.invoicegenerator.MyApplication
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Company
import com.example.documentgenerator.invoicegenerator.module.dataclasses.CompanyDataViewModel

@Composable
fun CompanyScreen (modifier: Modifier, companyDataViewModel: CompanyDataViewModel){
//    val companyList by companyDataViewModel.companyList.collectAsState()

    val companyName = "Honda"
    val companyId = 10

    val company= Company(companyId, companyName)
//    LaunchedEffect(Unit) {
//        companyDataViewModel.updateCompanyData(company)
        companyDataViewModel.insertCompanyData(company.companyName)
        companyDataViewModel.deleteCompanyData(companyId = 7,company.companyName)


//    }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
    Text("Company Screen", fontSize = 20.sp)
    Text("Company Name: ${company.companyName}")
    Text("Company Id: ${company.companyId}")

//        Text("All companies", fontSize = 20.sp)

//        LazyColumn {
//            items(companyList){companies->
//                Text("Company ID: ${companies.companyId}")
//                Text("Company ID: ${companies.companyName}")
//                Spacer(modifier = Modifier.height(20.dp))
//
//            }
//        }
    }
}