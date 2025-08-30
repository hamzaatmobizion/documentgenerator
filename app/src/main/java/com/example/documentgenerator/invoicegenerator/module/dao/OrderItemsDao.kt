package com.example.documentgenerator.invoicegenerator.module.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Orders
import kotlinx.coroutines.flow.Flow

//@Dao
//interface OrderItemsDao {
//    @Query("select *from orderItem")
//    fun getOrderItems(): Flow<List<OrderItem>>
//
//    @Insert
//    fun insertOrderItems(orderItem: OrderItem)
//
//    @Insert
//    fun insertOrderItems(customerName:String , Note:String , orderItem:List<OrderItem>)
//
//    @Query("DELETE from orderItem where orderId=:order_Id")
//    fun deleteOrder(order_Id:Int)
//}

//@Dao
//interface OrderItemsDao {
//    @Query("SELECT * FROM orders ORDER BY orderId DESC")
//    fun getAllOrders(): Flow<List<Orders>>
//
//    @Insert
//    fun insertOrder(order: Orders): Long
//
//    @Insert
//    fun insertOrderItems(items: List<OrderItem>)
//
//    @Query("SELECT * FROM orderItem")
//    fun getOrderItems(): Flow<List<OrderItem>>
//
//    @Query("SELECT * FROM orders WHERE orderId = :orderId")
//    fun getOrderById(orderId: Int): Flow<Orders>
//
//    @Query("SELECT * FROM orderItem WHERE order_id = :orderId")
//    fun getOrderItemsByOrderId(orderId: Int): Flow<List<OrderItem>>
//
//    @Update
//    suspend fun updateOrder(order: Orders)
//
//    @Query("DELETE FROM orderItem WHERE order_id = :orderId")
//    fun deleteOrderItemsByOrderId(orderId: Int)
//
//
//
//    @Query("DELETE FROM orderItem WHERE order_id = :orderId")
//    fun deleteOrder(orderId: Int)
//}

@Dao
interface OrderItemsDao {

    @Query("SELECT * FROM orders ORDER BY orderId DESC")
    fun getAllOrders(): Flow<List<Orders>>

    @Insert
    fun insertOrder(order: Orders): Long

    @Update
    suspend fun updateOrder(order: Orders)

    @Query("SELECT * FROM orders WHERE orderId = :order_id")
    fun getOrderByIdOnce(order_id: Int):Orders

    @Query("SELECT * FROM orders WHERE orderId = :orderId")
    fun getOrderById(orderId: Int): Flow<Orders>

    @Query("DELETE FROM orders WHERE orderId = :orderId")
    suspend fun deleteOrder(orderId: Int)

    @Insert
    fun insertOrderItems(items: List<OrderItem>)

    @Update
    suspend fun updateOrderItems(items: List<OrderItem>)

    @Query("SELECT * FROM orderItem")
    fun getOrderItems(): Flow<List<OrderItem>>

    @Query("SELECT * FROM orderItem WHERE order_id = :orderId")
    fun getOrderItemsByOrderId(orderId: Int): Flow<List<OrderItem>>

    @Query("DELETE FROM orderItem WHERE order_id = :orderId")
    suspend fun deleteOrderItemsByOrderId(orderId: Int)

    @Delete
    fun deleteOrderItem(orderItem: OrderItem)

}
