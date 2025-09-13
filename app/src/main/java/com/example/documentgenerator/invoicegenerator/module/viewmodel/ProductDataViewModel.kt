package com.example.documentgenerator.invoicegenerator.module.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.documentgenerator.invoicegenerator.MyApplication
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductDataViewModel : ViewModel() {
    private val _sharedData = MutableStateFlow<Product?>(null)
    val productData: StateFlow<Product?> = _sharedData

    val productDaoData = MyApplication.invoiceDatabase.productDao()

    fun updateSelectedProduct(product: Product?) {
        _sharedData.value = product
    }

//    fun updateProductData(data: Product) {
//        _sharedData.value = data
//    }

    fun insertProductData(
        productName: String,
        productDescription: String,
        productPrice: Double,
        productQuantity: Long,
        productImageUri: Uri?
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            productDaoData.insetProduct(
                Product(
                    productName = productName,
                    productDescription = productDescription,
                    price = productPrice,
                    productQuantity = productQuantity,
                    productImageUri = productImageUri?.toString()
                )
            )
        }
    }

    fun getProductById(productID: Int): Flow<Product> {
        return productDaoData.getProductById(product_id = productID)
    }

    fun deleteProduct(productId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            productDaoData.deleteById(productId = productId)
        }
    }

    fun getProductByIdAndName(productId: Int, productName: String) {
        viewModelScope.launch(Dispatchers.IO) {
            productDaoData.loadProductByIdAndName(
                product_id = productId,
                product_name = productName
            )

        }
    }

    fun getAllProducts(): Flow<List<Product>> {
        return productDaoData.getAllProducts()
    }

    fun updateProductData(
        productId: Int,
        productName: String,
        productDescription: String,
        productPrice: Float,
        productQuantity: Long,
        productImageUri: Uri?
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            productDaoData.updateProductData(
                product_id = productId,
                productName = productName,
                productDescription = productDescription,
                productPrice = productPrice,
                productQuantity = productQuantity,
                productImageUri = productImageUri?.toString()
            )
        }
    }
}