package com.example.documentgenerator.invoicegenerator.module.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.documentgenerator.invoicegenerator.MyApplication
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Order
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class OrderDataViewModel : ViewModel() {
//    val orderDoaData = MyApplication.invoiceDatabase.orderDao()
//
//
//    fun getAllOrders(): Flow<List<Order>> {
//        return orderDoaData.getAllOrders()
//    }
//
//    fun loadOrderByCustomerName(customerName: String) {
//        viewModelScope.launch(Dispatchers.IO) {
//            orderDoaData.loadOrderByCustomerName(customerName)
//        }
//    }
//
//    fun insertOrder(
//        companyName: String,
//        customerId: Int,
//        customerName: String,
//        productName: String,
//        productId: Int,
//        quantity: Long
//    ) {
//        viewModelScope.launch(Dispatchers.IO) {
//            orderDoaData.insetOrder(
//                Order(
//                    companyName = companyName,
//                    customerName = customerName,
//                    customerId = customerId,
//                    productName = productName,
//                    productId = productId,
//                    quantity = quantity
//                )
//            )
//        }
//    }
}