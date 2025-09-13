package com.example.documentgenerator.invoicegenerator.module.dataclasses

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.formatDate


@Entity(tableName = "order")
data class Order(
   @PrimaryKey(autoGenerate = true) val orderId: Int=0,
   @ColumnInfo(name = "company_name") val companyName: String,
   @ColumnInfo(name = "customer_id") val customerId: Int,
   @ColumnInfo(name = "customer_name") val customerName: String,
   @ColumnInfo(name = "product_name") val productName: String,
   @ColumnInfo(name = "product_id") val productId: Int,
    @ColumnInfo(name = "quantity") val quantity: Long
)

@Entity(tableName = "orders")
data class Orders(
   @PrimaryKey(autoGenerate = true) val orderId: Int = 0,
   @ColumnInfo("company_name") val companyName: String,
   @ColumnInfo("company_address") val companyAddress: String,
   @ColumnInfo("company_contact_number") val companyContactNumber: String,
   @ColumnInfo("customer_name") val customerName: String,
   @ColumnInfo("customer_address") val customerAddress: String,
   @ColumnInfo("customer_contact_number") val customerContactNumber: String,
   @ColumnInfo("note") val note: String,
   @ColumnInfo("order_key") val orderKey: String,
   @ColumnInfo("created_at") val createdAt :String = formatDate(System.currentTimeMillis()),
   @ColumnInfo("modified_at") val modifyAt: String = formatDate(System.currentTimeMillis()),
   @ColumnInfo("total_amount") val totalAmount : Double
)



