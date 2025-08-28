package com.example.documentgenerator.invoicegenerator.module.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.documentgenerator.invoicegenerator.module.dao.CompanyDao
import com.example.documentgenerator.invoicegenerator.module.dao.CustomerDao
import com.example.documentgenerator.invoicegenerator.module.dao.OrderDao
import com.example.documentgenerator.invoicegenerator.module.dao.OrderItemsDao
import com.example.documentgenerator.invoicegenerator.module.dao.ProductDao
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Company
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Order
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Orders
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product

@Database(entities = [Company::class, Customer::class, Product::class,  OrderItem::class, Orders::class], version = 1)
abstract class AppDatabase :RoomDatabase(){
    companion object {
        const val DB_NAME= "Invoice_db"
    }
    abstract fun companyDao (): CompanyDao
    abstract fun customerDao(): CustomerDao
    abstract fun productDao(): ProductDao
//    abstract fun orderDao(): OrderDao // Order::class
    abstract fun orderItemsDao():OrderItemsDao


}





