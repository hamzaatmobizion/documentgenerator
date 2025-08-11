package com.example.documentgenerator.invoicegenerator.module.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.documentgenerator.invoicegenerator.MyApplication
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CustomerDataViewModel : ViewModel() {
    private val _sharedData = MutableStateFlow<Customer?>(null)
    val customerData: StateFlow<Customer?> = _sharedData

    private val customerDoaData = MyApplication.invoiceDatabase.customerDao()

    fun updateSelectedCustomer(customer: Customer?) {
        _sharedData.value = customer
    }


//    fun updateCustomerData(data: Customer) {
//        _sharedData.value = data
//    }

    fun insertCustomerData(
        customerName: String,
        customerAddress: String,
        customerContactNumber: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            customerDoaData.insertCustomer(
                Customer(
                    customerName = customerName,
                    customerAddress = customerAddress,
                    customerContactNumber = customerContactNumber
                )
            )
        }
    }

    fun deleteByCustomerId(customerId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            customerDoaData.deleteByCustomerId(customer_Id = customerId)
        }
    }

    fun getCustomerById(customerID: Int): Flow<Customer> {
        return customerDoaData.getCustomerById(customer_id = customerID)
    }

    fun getCustomerByName(customerName: String) {
        viewModelScope.launch(Dispatchers.IO) {
            customerDoaData.findCustomerByName(customerName = customerName)
        }
    }

    fun getCustomerByIdAndName(customerId: Int, customerName: String) {
        viewModelScope.launch(Dispatchers.IO) {
            customerDoaData.findCustomerByIdAndName(customer_id = customerId, customerName)
        }
    }

    fun getAllCustomers(): Flow<List<Customer>> {
        return customerDoaData.getAllCustomers()
    }

    fun updateCustomerData(
        customerId: Int,
        customerName: String,
        customerAddress: String,
        customerContactNumber: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            customerDoaData.updateCustomerData(
                customer_id = customerId,
                customerName = customerName,
                customerAddress = customerAddress,
                contactNumber = customerContactNumber
            )

        }
    }

}