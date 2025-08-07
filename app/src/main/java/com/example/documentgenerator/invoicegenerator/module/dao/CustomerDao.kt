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

    @Query("SELECT * FROM customer WHERE customerId LIKE :customer_id")
    fun getCustomerById(customer_id: Int): Flow<Customer>

    @Query("SELECT * FROM customer WHERE customer_name LIKE :customerName")
    fun findCustomerByName(customerName : String): Customer

    @Query("SELECT * FROM customer WHERE customerId LIKE :customer_id AND customer_name =:customer_name")
    fun findCustomerByIdAndName(customer_id : Int, customer_name:String): Customer

    @Insert
    fun insertCustomer(customers: Customer)

    @Query("UPDATE customer SET customer_name=:customerName, customer_address=:customerAddress, contact_number=:contactNumber WHERE customerId=:customer_id")
    fun updateCustomerData(customer_id:Int ,customerName:String, customerAddress:String,contactNumber:String )

    @Delete
    fun delete(customer: Customer)

    @Query("DELETE FROM customer WHERE customerId =:customer_Id")
    fun deleteByCustomerId(customer_Id : Int)
}