package com.example.documentgenerator.invoicegenerator.module.dataclasses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.documentgenerator.invoicegenerator.MyApplication
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@Entity(tableName = "customer")
data class Customer(
    @PrimaryKey(autoGenerate = true) val customerId: Int=0,
   @ColumnInfo(name = "customer_name") val customerName: String,
    @ColumnInfo(name = "customer_address") val customerAddress: String,
    @ColumnInfo(name = "contact_number" ) val customerContactNumber: String
)
//class CustomerDataViewModel : ViewModel() {
//    private val _sharedData = MutableStateFlow<Customer?>(null)
//    val customerData: StateFlow<Customer?> = _sharedData
//
//    private val customerDoaData= MyApplication.invoiceDatabase.customerDao()
//    private val  customerList : Flow<List<Customer>> = customerDoaData.getAllCustomers()
//
//    fun updateCustomerData(data: Customer) {
//        _sharedData.value = data
//    }
//    fun insertCustomerData(customerName: String, customerAddress:String,customerContactNumber:Long){
//        viewModelScope.launch(Dispatchers.IO){
//            customerDoaData.insertCustomer(Customer(customerName = customerName, customerAddress = customerAddress, customerContactNumber = customerContactNumber))
//        }
//    }
//
//    fun deleteByCustomerId(customerId:Int){
//        viewModelScope.launch(Dispatchers.IO) {
//            customerDoaData.deleteByCustomerId(customer_Id = customerId)
//        }
//    }
//}
