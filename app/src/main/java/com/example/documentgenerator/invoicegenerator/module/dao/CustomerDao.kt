package com.example.documentgenerator.invoicegenerator.module.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao {
    @Query("SELECT * FROM customer")
    fun getAllCustomers():Flow<List<Customer>>

    @Query("SELECT *FROM customer WHERE customerId LIKE :customerId")
    fun loadAllCustomersById(customerId:IntArray):List<Customer>

    @Query("SELECT * FROM customer WHERE customer_name LIKE :customerName")
    fun findCustomerByName(customerName : String): Customer

    @Insert
    fun insertCustomer(vararg customers: Customer)

    @Delete
    fun delete(customer: Customer)
}