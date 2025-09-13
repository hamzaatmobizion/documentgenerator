package com.example.documentgenerator.invoicegenerator.module.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.documentgenerator.invoicegenerator.MyApplication
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Company
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CompanyDataViewModel : ViewModel() {
    private val _sharedData = MutableStateFlow<Company?>(null)
    val companyData: StateFlow<Company?> = _sharedData

    val companyDaoData = MyApplication.invoiceDatabase.companyDao()

    fun updateSelectedCompany(company: Company?) {
        _sharedData.value = company
    }


//    val companyList: StateFlow<List<Company>> = companydata.getAllCompanies()
//        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

//    fun updateCompanyData(data: Company) {
//        _sharedData.value = data
//    }

    fun insertCompanyData(companyName: String, companyAddress: String, companyContactNumber : String) {
        viewModelScope.launch(Dispatchers.IO) {
//            val existing = companydata.getCompanyByName(companyName)
//
//            if (existing == null) {

            companyDaoData.insertCompany(
                Company(
                    companyName = companyName,
                    companyAddress = companyAddress,
                    companyContactNumber = companyContactNumber
                )
            )
//            }
        }
    }

    fun getByCompanyName(companyName: String) {
        viewModelScope.launch(Dispatchers.IO) {
            companyDaoData.getCompanyByName(company_name = companyName)

        }
    }

    fun getCompanyById(companyID: Int): Flow<Company> {
        return companyDaoData.getCompanyById(companyId = companyID)
    }

    fun getAllCompanies(): Flow<List<Company>> {
        return companyDaoData.getAllCompanies()

    }

//    fun deleteCompanyData(companyId: Int, companyName: String, companyAddress: String) {
//        viewModelScope.launch(Dispatchers.IO) {
//            companyDaoData.delete(
//                Company(
//                    companyId = companyId,
//                    companyName = companyName,
//                    companyAddress = companyAddress
//                )
//            )
//        }
//    }

    fun deleteByCompanyName(companyName: String) {
        viewModelScope.launch(Dispatchers.IO) {
            companyDaoData.deleteByCompanyName(companyName)

        }
    }

    fun deleteItemRow(companyId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            companyDaoData.deleteItem(companyId = companyId)
        }
    }

    fun updateCompanyData(companyId: Int, companyName: String, companyAddress: String, companyContactNumber: String) {
        viewModelScope.launch(Dispatchers.IO) {
            companyDaoData.updateCompanyData(companyId, companyName, companyAddress, companyContactNumber)
        }
    }

}