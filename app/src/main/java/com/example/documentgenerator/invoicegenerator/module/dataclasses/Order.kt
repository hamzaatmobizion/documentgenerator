package com.example.documentgenerator.invoicegenerator.module.dataclasses

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "order")
data class Order(
   @PrimaryKey val orderId: Int,
   @ColumnInfo(name = "company_name") val companyName: String,
   @ColumnInfo(name = "customer_id") val customerId: Int,
   @ColumnInfo(name = "customer_name") val customerName: String,
   @ColumnInfo(name = "product_name") val productName: String,
   @ColumnInfo(name = "product_id") val productId: Int,
    @ColumnInfo(name = "quantity") val quantity: Int
)


