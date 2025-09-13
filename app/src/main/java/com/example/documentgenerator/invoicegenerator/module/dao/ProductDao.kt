package com.example.documentgenerator.invoicegenerator.module.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM product")
    fun getAllProducts(): Flow<List<Product>>

    @Query("SELECT * FROM product WHERE productId LIKE :product_id")
    fun loadProductsById(product_id : IntArray): List<Product>

    @Query("SELECT * FROM product WHERE productId LIKE :product_id")
    fun getProductById(product_id: Int): Flow<Product>

    @Query("SELECT * FROM product WHERE product_name LIKE  :product_name")
    fun loadProductByName(product_name: String):Product

    @Query("SELECT * FROM product WHERE productId=:product_id AND product_name LIKE  :product_name")
    fun loadProductByIdAndName(product_id:Int ,product_name: String):Product

    @Query("UPDATE product SET product_name=:productName, description=:productDescription, price=:productPrice, product_quantity=:productQuantity, product_image_uri=:productImageUri WHERE productId=:product_id ")
    fun updateProductData(product_id:Int,productName:String,productDescription:String,productPrice:Float, productQuantity:Long, productImageUri: String?)

    @Insert
    fun insetProduct(product: Product)


    @Delete
    fun deleteProduct(product: Product)

    @Query("DELETE FROM product WHERE productId = :productId")
    fun deleteById(productId :Int)
}