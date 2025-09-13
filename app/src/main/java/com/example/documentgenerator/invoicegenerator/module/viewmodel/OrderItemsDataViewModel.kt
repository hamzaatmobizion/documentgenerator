package com.example.documentgenerator.invoicegenerator.module.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.documentgenerator.invoicegenerator.MyApplication
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Orders
import com.example.documentgenerator.invoicegenerator.module.generateUniqueKey.generateOrderKey
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.formatDate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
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
        companyName: String,
        companyAddress: String,
        companyContactNumber: String,
        customerName: String,
        customerAddress: String,
        customerContactNumber : String,
        note: String,
        totalAmount :Double,
        items: List<OrderItem>
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val orderKey = generateOrderKey()
            val currentTime = formatDate(System.currentTimeMillis())
            val orderId = orderItemDataDao.insertOrder(
                Orders(
                    companyName = companyName,
                    companyAddress = companyAddress,
                    companyContactNumber = companyContactNumber,
                    customerName = customerName,
                    customerAddress = customerAddress,
                    customerContactNumber = customerContactNumber,
                    note = note,
                    orderKey = orderKey,
                    createdAt = currentTime,
                    modifyAt = currentTime,
                    totalAmount = totalAmount
                )
            ).toInt()

            val orderItemsWithOrderId = items.map {
                val totalOfEachItem = (it.price?: 0.0) * (it.quantity?:0L)
                it.copy(orderId = orderId, totalPriceOfEachItem = totalOfEachItem )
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
        companyName: String,
        companyAddress: String,
        companyContactNumber: String,
        customerName: String,
        customerAddress: String,
        customerContactNumber : String,
        note: String,
        totalAmount: Double,
        items: List<OrderItem>
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val existingOrder = orderItemDataDao.getOrderByIdOnce(orderId)
            val updatedOder = existingOrder.copy(
                companyName = companyName,
                companyAddress = companyAddress,
                companyContactNumber = companyContactNumber,
                customerName = customerName,
                customerAddress = customerAddress,
                customerContactNumber = customerContactNumber,
                note = note,
                totalAmount = totalAmount,
                modifyAt = formatDate(System.currentTimeMillis())
            )
            orderItemDataDao.updateOrder(updatedOder)

            val (newItem, existingItem) = items.partition { it.orderId == 0 }
            if (existingItem.isNotEmpty()) {
                val updateExistingItems = existingItem.map {
                    val totalOfEachItem = (it.price ?: 0.0) * (it.quantity ?: 0L)
                    it.copy(totalPriceOfEachItem = totalOfEachItem)
                }
                orderItemDataDao.updateOrderItems(updateExistingItems)
            }
            if (newItem.isNotEmpty()) {
                val newItemsWithOrderId = newItem.map {
                   val totalOfEachItem = (it.price?:0.0) * (it.quantity?:0L)
                    it.copy(orderId = orderId, totalPriceOfEachItem = totalOfEachItem) }
                orderItemDataDao.insertOrderItems(newItemsWithOrderId)
            }
        }

//    viewModelScope.launch(Dispatchers.IO) {
//        // Step 1: Update the Order
//        orderItemDataDao.updateOrder(Orders(orderId, customerName, note))
//
//        // Step 2: Split new and existing items
//        val (newItems, existingItems) = items.partition { it.id == 0 }
//
//        // Step 3: Update existing items
//        if (existingItems.isNotEmpty()) {
//            orderItemDataDao.updateOrderItems(existingItems)
//        }
//
//        // Step 4: Insert new items
//        if (newItems.isNotEmpty()) {
//            val newItemsWithOrderId = newItems.map { it.copy(orderId = orderId) }
//            orderItemDataDao.insertOrderItems(newItemsWithOrderId)
//        }
//    }
    }


    fun getAllOrders(): Flow<List<Orders>> {
        return orderItemDataDao.getAllOrders()
    }

    fun getOrderItems(): Flow<List<OrderItem>> {
        return orderItemDataDao.getOrderItems()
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
//    fun deleteOrderItem(orderItemId :Int){
//        viewModelScope.launch(Dispatchers.IO) {
//            orderItemDataDao.deleteOrderItemsByOrderId(orderItemId)
//        }
//    }
    fun deleteOrderItem(orderItem: OrderItem){
        viewModelScope.launch(Dispatchers.IO) {
            orderItemDataDao.deleteOrderItem(orderItem)
        }
    }

    fun deleteOrderItemAndUpdateTotal(
        orderItem: OrderItem,
        companyName: String,
        companyAddress: String,
        companyContactNumber: String,
        customerName: String,
        customerAddress: String,
        customerContactNumber : String,
        note: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            // Skip DB operations if orderId is invalid (unsaved item)
            if (orderItem.orderId == 0) return@launch

            // 1. Delete the selected item
            orderItemDataDao.deleteOrderItem(orderItem)

            //  Get remaining order items from DB
            val remainingItems = orderItemDataDao.getOrderItemsByOrderId(orderItem.orderId)
                .first() // collect the Flow synchronously

            //  Calculate total only from remaining items
            val updatedTotal = remainingItems.sumOf {
                (it.price ?: 0.0) * (it.quantity ?: 0L)
            }

            //  Get the order from DB
            val existingOrder = orderItemDataDao.getOrderByIdOnce(orderItem.orderId)

            //  Safety check
            val updatedOrder = existingOrder.copy(
                companyName = companyName,
                companyAddress = companyAddress,
                companyContactNumber = companyContactNumber,
                customerName = customerName,
                customerAddress = customerAddress,
                customerContactNumber = customerContactNumber,
                note = note,
                totalAmount = updatedTotal,
                modifyAt = formatDate(System.currentTimeMillis())
            )
            orderItemDataDao.updateOrder(updatedOrder)
        }
    }
}
