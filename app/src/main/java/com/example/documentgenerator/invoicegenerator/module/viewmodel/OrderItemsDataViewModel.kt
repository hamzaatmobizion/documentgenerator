package com.example.documentgenerator.invoicegenerator.module.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.documentgenerator.invoicegenerator.MyApplication
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Orders
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

//class OrderItemsDataViewModel:ViewModel() {
//
//
//    private val orderItemDataDao = MyApplication.invoiceDatabase.orderItemsDao()
//
//    fun insertOrderItemData(
//        customerName:String,
//        description: String,
//        items: List<OrderItem>
//    ){
//        viewModelScope.launch (Dispatchers.IO){
//            orderItemDataDao.insertOrderItems(customerName,description,items)
//        }
//    }
//
//    fun getOrders():Flow<List<OrderItem>>{
//        return orderItemDataDao.getOrderItems()
//    }
//
//    fun deleteOrder(orderId:Int){
//        viewModelScope.launch(Dispatchers.IO) {
//            orderItemDataDao.deleteOrder(orderId = orderId)
//        }
//    }
//
//}
//class OrderItemsDataViewModel : ViewModel() {
//
//    private val orderItemDataDao = MyApplication.invoiceDatabase.orderItemsDao()
//
//    fun insertOrderItemData(
//        customerName: String,
//        note: String, // description -> note (as per Order entity)
//        items: List<OrderItem>
//    ) {
//        viewModelScope.launch(Dispatchers.IO) {
//            // Step 1: Insert Order
//            val orderId = orderItemDataDao.insertOrder(Orders(customerName = customerName, note = note)).toInt()
//
//            // Step 2: Map OrderItems with the generated orderId
//            val orderItemsWithOrderId = items.map {
//                it.copy(orderId = orderId)
//            }
//
//            // Step 3: Insert order items
//            orderItemDataDao.insertOrderItems(orderItemsWithOrderId)
//        }
//    }
//
////    fun getOrders(): Flow<List<OrderItem>> {
////        return orderItemDataDao.getOrderItems()
////    }
//fun updateOrderItemData(
//    orderId: Int,
//    customerName: String,
//    note: String,
//    items: List<OrderItem>
//) {
//    viewModelScope.launch(Dispatchers.IO) {
//        orderItemDataDao.updateOrder(Orders(orderId, customerName, note))
//        orderItemDataDao.deleteOrderItemsByOrderId(orderId)
//        orderItemDataDao.insertOrderItems(items.map { it.copy(orderId = orderId) })
//    }
//}
//
//    fun getAllOrders(): Flow<List<Orders>> {
//    return orderItemDataDao.getAllOrders()
//}
//    fun getOrderById(orderId: Int): Flow<Orders> {
//        return orderItemDataDao.getOrderById(orderId)
//    }
//
//    fun getOrderItemsByOrderId(orderId: Int): Flow<List<OrderItem>> {
//        return orderItemDataDao.getOrderItemsByOrderId(orderId)
//    }
//
//
//
//
//    fun deleteOrder(orderId: Int) {
//        viewModelScope.launch(Dispatchers.IO) {
//            orderItemDataDao.deleteOrder(orderId = orderId)
//        }
//    }
//}

class OrderItemsDataViewModel : ViewModel() {

    private val orderItemDataDao = MyApplication.invoiceDatabase.orderItemsDao()

    // Insert new order with items
    fun insertOrderItemData(
        customerName: String,
        note: String,
        items: List<OrderItem>
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val orderId = orderItemDataDao.insertOrder(
                Orders(customerName = customerName, note = note)
            ).toInt()

            val orderItemsWithOrderId = items.map {
                it.copy(orderId = orderId)
            }

            orderItemDataDao.insertOrderItems(orderItemsWithOrderId)
        }
    }

//    // Update order and existing order items (by ID)
//    fun updateOrderItemData(
//        orderId: Int,
//        customerName: String,
//        note: String,
//        items: List<OrderItem>
//    ) {
//        viewModelScope.launch(Dispatchers.IO) {
//            // Step 1: Update Order
//            orderItemDataDao.updateOrder(Orders(orderId, customerName, note))
//
//            // Step 2: Update existing OrderItems (must have correct id)
//            orderItemDataDao.updateOrderItems(items)
//        }
//    }
fun updateOrderItemData(
    orderId: Int,
    customerName: String,
    note: String,
    items: List<OrderItem>
) {
    viewModelScope.launch(Dispatchers.IO) {
        // Step 1: Update the Order
        orderItemDataDao.updateOrder(Orders(orderId, customerName, note))

        // Step 2: Split new and existing items
        val (newItems, existingItems) = items.partition { it.id == 0 }

        // Step 3: Update existing items
        if (existingItems.isNotEmpty()) {
            orderItemDataDao.updateOrderItems(existingItems)
        }

        // Step 4: Insert new items
        if (newItems.isNotEmpty()) {
            val newItemsWithOrderId = newItems.map { it.copy(orderId = orderId) }
            orderItemDataDao.insertOrderItems(newItemsWithOrderId)
        }
    }
}


    fun getAllOrders(): Flow<List<Orders>> {
        return orderItemDataDao.getAllOrders()
    }

    fun getOrderById(orderId: Int): Flow<Orders> {
        return orderItemDataDao.getOrderById(orderId)
    }

    fun getOrderItemsByOrderId(orderId: Int): Flow<List<OrderItem>> {
        return orderItemDataDao.getOrderItemsByOrderId(orderId)
    }

    fun deleteOrder(orderId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            orderItemDataDao.deleteOrderItemsByOrderId(orderId)
            orderItemDataDao.deleteOrder(orderId)
        }
    }
}
