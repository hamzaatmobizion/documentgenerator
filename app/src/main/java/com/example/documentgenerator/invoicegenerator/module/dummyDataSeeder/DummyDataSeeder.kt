package com.example.documentgenerator.invoicegenerator.module.dummyDataSeeder

import android.content.Context
import android.util.Log
import com.example.documentgenerator.invoicegenerator.module.database.AppDatabase
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Company
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Customer
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Orders
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.formatDate
import kotlinx.coroutines.flow.first

//object DummyDataSeeder {
//
//     suspend fun populate(context: Context, db: AppDatabase) {
//        val packageName = context.packageName
//        Log.d("DummyDataSeeder", "Starting dummy data insertion...")
//
//        // 1. Companies
//        val companies = List(10) { index ->
//            Company(
//                companyName = "Company $index",
//                companyAddress = "123${index} Street, City",
//                companyContactNumber = "92988${1220 + index}"
//            )
//        }
//        companies.forEach { db.companyDao().insertCompany(it) }
//
//        // 2. Customers
//        val customers = List(10) { index ->
//            Customer(
//                customerName = "Customer $index",
//                customerAddress = "456${index} Avenue, Town",
//                customerContactNumber = "99988${1000 + index}"
//            )
//        }
//        customers.forEach { db.customerDao().insertCustomer(it) }
//
//        // 3. Products
//        val imageNames = listOf(
//            "ic_launcher_background",
//            "baseline_recommend_24",
//
//        )
//
//        val products = List(10) { index ->
//            val imageName = imageNames.random()
//            val imageUri = "android.resource://$packageName/drawable/$imageName"
//            Product(
//                productName = "Product $index",
//                productDescription = "Description for product $index",
//                price = (10..100).random().toDouble(),
//                productQuantity = (1..50).random().toLong(),
//                productImageUri = imageUri
////                productImageUri = "android.resource://$packageName/drawable/ic_launcher_background"
//
//            )
//        }
//        products.forEach { db.productDao().insetProduct(it) }
//
//        val productList = db.productDao().getAllProducts().first()
//
//        // 4. Orders and OrderItems
//        if (productList.isNotEmpty()) {
//            repeat(10) { index ->
//                val customerName = "Customer $index"
//                val note = "This is a test note for order $index"
//                val orderKey = "ORDER${System.currentTimeMillis()}_$index"
//                val orderTime = formatDate(System.currentTimeMillis())
//
//                val selectedProducts = productList.shuffled().take(2)
//
//                val orderItems = selectedProducts.map { product ->
//                    val quantity = (1..5).random().toLong()
//                    val totalPrice = product.price * quantity
//                    OrderItem(
//                        orderId = 0,
//                        productId = product.productId,
//                        description = product.productDescription,
//                        price = product.price,
//                        quantity = quantity,
//                        totalPriceOfEachItem = totalPrice
//                    )
//                }
//
//                val totalAmount = orderItems.sumOf { it.totalPriceOfEachItem ?: 0.0 }
//
//                val order = Orders(
//                    customerName = customerName,
//                    note = note,
//                    orderKey = orderKey,
//                    createdAt = orderTime,
//                    modifyAt = orderTime,
//                    totalAmount = totalAmount
//                )
//
//                val orderId = db.orderItemsDao().insertOrder(order).toInt()
//
//                val finalOrderItems = orderItems.map { it.copy(orderId = orderId) }
//
//                db.orderItemsDao().insertOrderItems(finalOrderItems)
//            }
//        }
//
//        Log.d("DummyDataSeeder", "Dummy data insertion complete.")
//    }
//}

object DummyDataSeeder {

    suspend fun populate(context: Context, db: AppDatabase) {
        val packageName = context.packageName
        Log.d("DummyDataSeeder", "Starting dummy data insertion...")

        // 1. Companies
        val companies = List(10) { index ->
            Company(
                companyName = "Company $index",
                companyAddress = "123${index} Street, City",
                companyContactNumber = "92988${1220 + index}"
            )
        }
        companies.forEach { db.companyDao().insertCompany(it) }

        // 2. Customers
        val customers = List(10) { index ->
            Customer(
                customerName = "Customer $index",
                customerAddress = "456${index} Avenue, Town",
                customerContactNumber = "99988${1000 + index}"
            )
        }
        customers.forEach { db.customerDao().insertCustomer(it) }

        // 3. Products
        val imageNames = listOf(
            "ic_launcher_background",
            "baseline_recommend_24",
        )

        val products = List(10) { index ->
            val imageName = imageNames.random()
            val imageUri = "android.resource://${context.packageName}/drawable/$imageName"
            Product(
                productName = "Product $index",
                productDescription = "Description for product $index",
                price = (10..100).random().toDouble(),
                productQuantity = (1..50).random().toLong(),
                productImageUri = imageUri
            )
        }
        products.forEach { db.productDao().insetProduct(it) }

        val productList = db.productDao().getAllProducts().first()
        val companyList = db.companyDao().getAllCompanies().first()
        val customerList = db.customerDao().getAllCustomers().first()

        // 4. Orders and OrderItems
        if (productList.isNotEmpty() && customerList.isNotEmpty() && companyList.isNotEmpty()) {
            repeat(10) { index ->
                val customer = customerList[index % customerList.size]
                val company = companyList[index % companyList.size]

                val note = "This is a test note for order $index"
                val orderKey = "ORDER${System.currentTimeMillis()}_$index"
                val orderTime = formatDate(System.currentTimeMillis())

                val selectedProducts = productList.shuffled().take(2)

                val orderItems = selectedProducts.map { product ->
                    val quantity = (1..5).random().toLong()
                    val totalPrice = product.price * quantity
                    OrderItem(
                        orderId = 0,
                        productId = product.productId,
                        description = product.productDescription,
                        price = product.price,
                        quantity = quantity,
                        totalPriceOfEachItem = totalPrice,
                        productImageUri = product.productImageUri
                    )
                }

                val totalAmount = orderItems.sumOf { it.totalPriceOfEachItem ?: 0.0 }

                val order = Orders(
                    companyName = company.companyName,
                    companyAddress = company.companyAddress,
                    companyContactNumber = company.companyContactNumber,
                    customerName = customer.customerName,
                    customerAddress = customer.customerAddress,
                    customerContactNumber = customer.customerContactNumber,
                    note = note,
                    orderKey = orderKey,
                    createdAt = orderTime,
                    modifyAt = orderTime,
                    totalAmount = totalAmount
                )

                val orderId = db.orderItemsDao().insertOrder(order).toInt()

                val finalOrderItems = orderItems.map { it.copy(orderId = orderId) }

                db.orderItemsDao().insertOrderItems(finalOrderItems)
            }
        }

        Log.d("DummyDataSeeder", "Dummy data insertion complete.")
    }
}
