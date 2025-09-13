package com.example.documentgenerator.invoicegenerator.module.dataclasses

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.documentgenerator.invoicegenerator.MyApplication
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Entity(tableName = "company")
data class Company(
    @PrimaryKey(autoGenerate = true) var companyId: Int = 0,
    @ColumnInfo(name = "company_name") var companyName: String,
    @ColumnInfo(name = "company_address") var companyAddress: String,
    @ColumnInfo(name = "company_contact_number") var companyContactNumber: String
)

//class CompanyDataViewModel : ViewModel() {
//    private val _sharedData = MutableStateFlow<Company?>(null)
//    val companyData: StateFlow<Company?> = _sharedData
//
//    val companydata= MyApplication.invoiceDatabase.companyDao()
//
////    val companyList: StateFlow<List<Company>> = companydata.getAllCompanies()
////        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
//
//    fun updateCompanyData(data: Company) {
//        _sharedData.value = data
//    }
//
//    fun insertCompanyData(companyName: String){
//        viewModelScope.launch(Dispatchers.IO){
////            val existing = companydata.getCompanyByName(companyName)
////
////            if (existing == null) {
//
//            companydata.insertCompany(Company(companyName = companyName))
////            }
//        }
//    }
//    fun deleteCompanyData(companyId: Int ,companyName: String){
//        viewModelScope.launch(Dispatchers.IO) {
//            companydata.delete(Company(companyId = companyId, companyName = companyName))
//        }
//    }
//
//}