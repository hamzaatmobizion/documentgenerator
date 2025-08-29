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

@Composable
fun OrderRowDesign(orderId:Int, customerName:String, note:String, onClick: () -> Unit){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .clickable {
                onClick()
            },
//                    colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(
            10.dp
        )) {
            Text("Order ID: $orderId", fontWeight = FontWeight.Bold)
            Text("Order key: ")
            Text("Create at: ")
            Text("Customer: $customerName", maxLines = 1)
            if (note.isNotEmpty()) {
                Text("Note: $note", maxLines = 1)
            }
        }
    }
}