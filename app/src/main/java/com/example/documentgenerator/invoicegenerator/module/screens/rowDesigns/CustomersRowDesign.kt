package com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.documentgenerator.R
/*
//@Composable
//fun CustomersRowDesign(
//    modifier: Modifier = Modifier,
//    customerName: String,
//    customerAddress: String,
//    customerContactNumber: String,
//    onClick: () -> Unit
//) {
//    Card(
//        elevation = CardDefaults.elevatedCardElevation(5.dp),
//        shape = RoundedCornerShape(10.dp),
//        modifier = Modifier
//            .fillMaxWidth()
//            .clickable { onClick() }) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.Start,
//            modifier = Modifier
//                .background(color = colorResource(R.color.main_color))
//                .padding(8.dp)
//                .fillMaxWidth()
//        ) {
//            Box {
//                Column(
//                    horizontalAlignment = Alignment.Start,
//                    verticalArrangement = Arrangement.Center
//                ) {
//
//                    Row {
//                        Text(
//                            stringResource(R.string.customer_name_),
//                            fontSize = 12.sp,
//                            fontWeight = FontWeight.SemiBold,
//                            color = colorResource(R.color.text_color)
//                        )
//                        Text(
//                            customerName,
//                            fontSize = 12.sp,
//                            maxLines = 1,
//                            color = colorResource(R.color.text_color)
//                        )
//
//                    }
//                    Spacer(modifier = Modifier.height(4.dp))
//                    Spacer(
//                        modifier = Modifier
//                            .height(1.dp)
//                            .fillMaxWidth()
//                            .background(
//                                color = colorResource(
//                                    R.color.background_color
//                                )
//                            )
//                    )
//                    Spacer(modifier = Modifier.height(4.dp))
//                    Row {
//                        Text(
//                            stringResource(R.string.customer_address_),
//                            fontSize = 12.sp,
//                            fontWeight = FontWeight.SemiBold,
//                            color = colorResource(R.color.text_color)
//                        )
//                        Text(
//                            customerAddress,
//                            fontSize = 12.sp,
//                            maxLines = 1,
//                            color = colorResource(R.color.text_color)
//                        )
//
//                    }
//                    Spacer(modifier = Modifier.height(4.dp))
//                    Spacer(
//                        modifier = Modifier
//                            .height(1.dp)
//                            .fillMaxWidth()
//                            .background(
//                                color = colorResource(
//                                    R.color.background_color
//                                )
//                            )
//                    )
//                    Spacer(modifier = Modifier.height(4.dp))
//                    Row {
//                        Text(
//                            stringResource(R.string.contact_number_),
//                            fontSize = 12.sp,
//                            fontWeight = FontWeight.SemiBold,
//                            color = colorResource(R.color.text_color)
//                        )
//                        Text(
//                            customerContactNumber,
//                            fontSize = 12.sp,
//                            maxLines = 1,
//                            color = colorResource(R.color.text_color)
//                        )
//
//                    }
//                }
//            }
//        }
//    }
//}
*/

@Composable
fun CustomersRowDesign(
    modifier: Modifier = Modifier,
    customerName: String,
    customerAddress: String,
    customerContactNumber: String,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(5.dp),
        modifier = Modifier.clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = colorResource(R.color.main_color))
                .padding(start = 10.dp, end = 10.dp)
        ) {

            Spacer(
                modifier = Modifier
                .height(4.dp)
                .fillMaxWidth()
            )
            Row {
                Text(
                    stringResource(R.string.customer_name_),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.text_color)
                )
                Text(
                    customerName,
                    fontSize = 12.sp,
                    color = colorResource(R.color.text_color),
                    maxLines = 1
                )
            }
            Spacer(
                modifier = Modifier
                .height(4.dp)
                .fillMaxWidth()
            )
            Spacer(
                modifier = Modifier
                    .height(1.dp)
                    .fillMaxWidth()
                    .background(color = colorResource(R.color.background_color))
            )
            Spacer(
                modifier = Modifier
                .height(4.dp)
                .fillMaxWidth()
            )
            Row {
                Text(
                    stringResource(R.string.customer_address_),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.text_color)
                )
                Text(
                    customerAddress,
                    fontSize = 12.sp,
                    color = colorResource(R.color.text_color),
                    maxLines = 1
                )
            }
            Spacer(
                modifier = Modifier
                .height(4.dp)
                .fillMaxWidth()
            )
            Spacer(
                modifier = Modifier
                    .height(1.dp)
                    .fillMaxWidth()
                    .background(color = colorResource(R.color.background_color))
            )
            Spacer(
                modifier = Modifier
                .height(4.dp)
                .fillMaxWidth()
            )
            Row {
                Text(
                    stringResource(R.string.contact_number_),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.text_color)
                )
                Text(
                    customerContactNumber,
                    fontSize = 12.sp,
                    color = colorResource(R.color.text_color),
                    maxLines = 1
                )
            }
            Spacer(
                modifier = Modifier
                .height(4.dp)
                .fillMaxWidth()
            )
        }
    }
}