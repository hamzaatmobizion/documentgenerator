package com.example.documentgenerator.invoicegenerator.module.dataclasses

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orderItem")
data class SelectedProduct(
//    @PrimaryKey(autoGenerate = true) val orderKey: Int = 0,
    @ColumnInfo(name= "name") val name: String,
    @ColumnInfo(name = "price")val price: Float,
    @ColumnInfo(name = "quantity")val quantity: Long
)