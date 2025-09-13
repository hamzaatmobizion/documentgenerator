package com.example.documentgenerator.invoicegenerator.module.dataclasses

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

//@Entity(tableName = "orderItem", foreignKeys = [ForeignKey(
//    entity = Product::class,
//    parentColumns = arrayOf("productId"),
//    childColumns = arrayOf("order_key"),
//    onUpdate = ForeignKey.CASCADE,
//    onDelete = ForeignKey.CASCADE
//)]
//)
//data class OrderItem(
//    @PrimaryKey(autoGenerate = true) val orderId :Int=0,
//    @ColumnInfo(name = "order_key") val orderKey: Int,
//    @ColumnInfo(name= "description") val description: String?= null,
//    @ColumnInfo(name = "price")val price: Float? = null,
//    @ColumnInfo(name = "quantity")val quantity: Long? = null
//)

@Entity(
    tableName = "orderItem",
    foreignKeys = [
        ForeignKey(
            entity = Product::class,
            parentColumns = ["productId"],
            childColumns = ["product_Id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Orders::class,
            parentColumns = ["orderId"],
            childColumns = ["order_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("product_Id"), Index("order_id")]
)
@Parcelize
data class OrderItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "order_id") val orderId: Int,       // Foreign key to Order
    @ColumnInfo(name = "product_Id") val productId: Int,     // Product ID
    val description: String? = null,
    val price: Double? = null,
    val quantity: Long? = null,
    val totalPriceOfEachItem: Double? =null,
    val productImageUri: String? = null
): Parcelable


@Entity(tableName = "selectedProduct")
data class SelectedProduct(
//    @PrimaryKey(autoGenerate = true) val orderKey: Int = 0,
    @ColumnInfo(name= "name") val name: String,
    @ColumnInfo(name = "price")val price: Double,
    @ColumnInfo(name = "quantity")val quantity: Long
)