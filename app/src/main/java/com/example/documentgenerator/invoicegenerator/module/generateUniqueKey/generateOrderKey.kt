package com.example.documentgenerator.invoicegenerator.module.generateUniqueKey

import java.text.SimpleDateFormat
import java.util.*
import java.util.UUID

fun generateOrderKey(): String {
    val dateFormat = SimpleDateFormat("yyMMddHHmmss", Locale.getDefault())
    val timestamp = dateFormat.format(Date())
    return "ORD$timestamp"
} // output : ORD250813134512


//fun generateOrderKey(): String {
//    val timestamp = System.currentTimeMillis()
//    return "ORD-$timestamp"
//} // output: ORD-1723564478123


//fun generateOrderKey(): String {
//    return "ORD-${UUID.randomUUID()}"
//}   // output: ORD-1f3b45c9-8a3a-4a90-bd6b-83a67d5c2527