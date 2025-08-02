package com.example.documentgenerator.invoicegenerator.module.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product

@Dao
interface ProductDao {
    @Query("SELECT * FROM product")
    fun getAllProducts(): List<Product>

    @Query("SELECT * FROM product WHERE productId LIKE :product_id")
    fun loadProductsById(product_id : IntArray): List<Product>

    @Query("SELECT * FROM product WHERE product_name LIKE  :product_name")
    fun loadProductByName(product_name: String):Product

    @Insert
    fun insetProduct(vararg product: Product)

    @Delete
    fun deleteProduct(product: Product)
}