package com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview
@Composable
fun ItemsOrderHeaderDesign(){
    Box (modifier = Modifier.padding(top = 10.dp)
//        .background(color = Color.White)
    ){

        Row (modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp)){
            Text("Product Name", fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(.5f))
            Spacer(modifier = Modifier
                .width(1.dp)
                .height(13.dp)
//                .background(color = colorResource(R.color.main_color))
            )
            Text("Price", fontSize = 11.sp,fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.weight(.25f))
            Spacer(modifier = Modifier
                .width(1.dp)
                .height(13.dp)
//                .background(color = colorResource(R.color.main_color))
            )
            Text("Quantity", fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.weight(.25f))
            Text("Total", fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.weight(.25f))
        }
    }
}

//@Composable
//fun TotalAmount(totalAmount: Double=20.0){
//    Box (modifier = Modifier.padding(top = 10.dp)
////        .background(color = Color.White)
//    ){
//        Spacer(modifier = Modifier
//            .fillMaxWidth()
//            .height(10.dp)
//        )
//        Row (modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp)){
//            Text("Total amount", fontSize = 12.sp, fontWeight = FontWeight.Bold,  textAlign = TextAlign.Center, modifier = Modifier.weight(.5f))
//            Spacer(modifier = Modifier
//                .width(1.dp)
//                .height(13.dp)
////                .background(color = colorResource(R.color.main_color))
//            )
//            Text("$totalAmount", fontSize = 12.sp,fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.weight(.40f))
//        }
//        Spacer(modifier = Modifier
//            .fillMaxWidth()
//            .height(10.dp)
//        )
//    }
//}
