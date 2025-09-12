package com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Orders
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.formatDate

//@Composable
//fun OrderRowDesign(orderId:Int, customerName:String, note:String, onClick: () -> Unit){
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(4.dp)
//            .clickable {
//                onClick()
//            },
////                    colors = CardDefaults.cardColors(containerColor = Color.White),
//        elevation = CardDefaults.cardElevation(4.dp)
//    ) {
//        Column(modifier = Modifier.padding(
//            10.dp
//        )) {
//            Text("Order ID: $orderId", fontWeight = FontWeight.Bold)
//            Text("Order key: ")
//            Text("Create at: ")
//            // if update date then also show modify at
//            Text("Modify at: ")
//            Text("Customer: $customerName", maxLines = 1)
//            if (note.isNotEmpty()) {
//                Text("Note: $note", maxLines = 1)
//            }
//            Text("Total amount: ")
//        }
//    }
//}

@Composable
fun OrderRowDesign(order: Orders, totalAmount: Double, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
//            Text("Order ID: ${order.orderId}", fontWeight = FontWeight.Bold)
            Text("Order key: ${order.orderKey}", fontWeight = FontWeight.Bold)
            Text("Created at: ${order.createdAt}")
            if (order.createdAt != order.modifyAt) {
                Text("Modified at: ${order.modifyAt}")
            }
            Text("Customer: ${order.customerName}", maxLines = 1)
            if (order.note.isNotEmpty()) {
                Text("Note: ${order.note}", maxLines = 1)
            }
//            Text("Total amount: ${order.totalAmount}")
            Text("Total amount: %.2f".format(order.totalAmount))

        }
    }
}
