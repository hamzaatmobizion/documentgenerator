package com.example.documentgenerator.invoicegenerator.module.dataclasses

import androidx.lifecycle.ViewModel
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Entity(tableName = "product")
data class Product(
  @PrimaryKey  val productId: Int,
    @ColumnInfo(name = "product_name") val productName: String,
   @ColumnInfo(name = "description") val productDescription: String,
   @ColumnInfo(name = "price") val price: Int,
   @ColumnInfo(name = "product_quantity") val productQuantity: Int
)
class ProductDataViewModel : ViewModel() {
    private val _sharedData = MutableStateFlow<Product?>(null)
    val productData: StateFlow<Product?> = _sharedData

    fun updateProductData(data: Product) {
        _sharedData.value = data
    }
}
