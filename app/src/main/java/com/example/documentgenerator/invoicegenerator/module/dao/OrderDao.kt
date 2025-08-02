package com.example.documentgenerator.invoicegenerator.module.dao

import android.adservices.adid.AdId
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Order

@Dao
interface OrderDao {
    @Query("SELECT * FROM `order`")
    fun getAllOrders():List<Order>

    @Query("SELECT * FROM `order` WHERE orderId LIKE :orderId")
    fun loadOrderById(orderId: IntArray) :List<Order>

    @Query("SELECT * FROM `order` WHERE customer_name LIKE :customer_name")
    fun loadOrderByCustomerName(customer_name: String):Order

    @Insert
    fun insetAllOrders(vararg orders :Order)

    @Delete
    fun delete( order : Order)

}