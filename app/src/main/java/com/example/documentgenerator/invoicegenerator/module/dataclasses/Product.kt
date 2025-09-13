package com.example.documentgenerator.invoicegenerator.module.dataclasses

import androidx.lifecycle.ViewModel
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Entity(tableName = "product")
data class Product(
  @PrimaryKey(autoGenerate = true) val productId: Int=0,
    @ColumnInfo(name = "product_name") val productName: String,
   @ColumnInfo(name = "description") val productDescription: String,
   @ColumnInfo(name = "price") val price: Double,
   @ColumnInfo(name = "product_quantity") val productQuantity: Long,
  @ColumnInfo(name = "product_image_uri") val productImageUri: String? = null  // NEW FIELD
)
//class ProductDataViewModel : ViewModel() {
//    private val _sharedData = MutableStateFlow<Product?>(null)
//    val productData: StateFlow<Product?> = _sharedData
//
//    fun updateProductData(data: Product) {
//        _sharedData.value = data
//    }
//}
