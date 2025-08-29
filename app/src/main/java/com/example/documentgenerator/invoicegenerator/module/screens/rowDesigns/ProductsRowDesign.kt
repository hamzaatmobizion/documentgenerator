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
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import com.example.documentgenerator.R

/*
//@Composable
//fun ProductsRowDesign(
//    modifier: Modifier = Modifier,
//    productName: String,
//    productDescription: String,
//    productPrice: Float,
//    productQuantity: Long,
//    onClick: () -> Unit
//) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
////        .background(color = colorResource(R.color.dark_orange_shade))
//            .clickable { onClick() },
//        elevation = CardDefaults.elevatedCardElevation(5.dp),
//        shape = RoundedCornerShape(10.dp),
//    ) {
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
//                    Row {
//                        Text(
//                            stringResource(R.string.product_name_),
//                            fontSize = 12.sp,
//                            fontWeight = FontWeight.SemiBold,
//                            color = colorResource(R.color.text_color)
//                        )
//                        Text(
//                            productName,
//                            fontSize = 12.sp,
//                            color = colorResource(R.color.text_color),
//                            maxLines = 1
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
//                            stringResource(R.string.product_description_),
//                            fontSize = 12.sp,
//                            fontWeight = FontWeight.SemiBold,
//                            color = colorResource(R.color.text_color)
//                        )
//                        Text(
//                            productDescription,
//                            fontSize = 12.sp,
//                            color = colorResource(R.color.text_color),
//                            maxLines = 1
//                        )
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
//                            stringResource(R.string.product_price_),
//                            fontSize = 12.sp,
//                            fontWeight = FontWeight.SemiBold,
//                            color = colorResource(R.color.text_color)
//                        )
//                        Text(
//                            productPrice.toString(),
//                            fontSize = 12.sp,
//                            color = colorResource(R.color.text_color),
//                            maxLines = 1
//                        )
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
//                            stringResource(R.string.product_quantity_),
//                            fontSize = 12.sp,
//                            fontWeight = FontWeight.SemiBold,
//                            color = colorResource(R.color.text_color)
//                        )
//                        Text(
//                            productQuantity.toString(),
//                            fontSize = 12.sp,
//                            color = colorResource(R.color.text_color),
//                            maxLines = 1
//                        )
//                    }
//                }
//            }
//        }
//    }
//}
*/

@Composable
fun ProductsRowDesign(
    modifier: Modifier = Modifier,
    productName: String,
    productDescription: String,
    productPrice: Double,
    productQuantity: Long,
    onClick: () -> Unit
) {
    Card(
        elevation = CardDefaults.cardElevation(5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
//                .fillMaxWidth()
//                .background(color = colorResource(R.color.main_color))
                .padding(10.dp)
        ) {
//            Spacer(
//                modifier = Modifier
//                .fillMaxWidth()
//                .height(4.dp)
//            )
//            Row {
                Text(
                    stringResource(R.string.product_name_) + productName,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
//                    fontSize = 12.sp,
//                    fontWeight = FontWeight.SemiBold,
//                    color = colorResource(R.color.text_color)
                )
//                Text(
//                    productName,
////                    fontSize = 12.sp,
////                    color = colorResource(R.color.text_color),
//                    maxLines = 1
//                )
//            }
//            Spacer(
//                modifier = Modifier
//                .fillMaxWidth()
//                .height(4.dp)
//            )
//            Spacer(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(1.dp)
////                    .background(color = colorResource(R.color.background_color))
//            )
//            Spacer(
//                modifier = Modifier
//                .fillMaxWidth()
//                .height(4.dp)
//            )

//            Row {
                Text(
                    stringResource(R.string.product_description_) + productDescription, maxLines = 1
//                    fontSize = 12.sp,
//                    fontWeight = FontWeight.SemiBold,
//                    color = colorResource(R.color.text_color)
                )
//                Text(
//                    productDescription,
////                    fontSize = 12.sp,
////                    color = colorResource(R.color.text_color),
//                    maxLines = 1
//                )
//            }
//            Spacer(
//                modifier = Modifier
//                .fillMaxWidth()
//                .height(4.dp)
//            )
//            Spacer(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(1.dp)
////                    .background(color = colorResource(R.color.background_color))
//            )
//            Spacer(
//                modifier = Modifier
//                .fillMaxWidth()
//                .height(4.dp)
//            )
//            Row {
                Text(
                    stringResource(R.string.product_price_) + "${productPrice}", maxLines = 1
//                    fontSize = 12.sp,
//                    fontWeight = FontWeight.SemiBold,
//                    color = colorResource(R.color.text_color)
                )
//                Text(
//                    "$productPrice",
////                    fontSize = 12.sp,
////                    color = colorResource(R.color.text_color),
//                    maxLines = 1
//                )
//            }
//            Spacer(
//                modifier = Modifier
//                .fillMaxWidth()
//                .height(4.dp)
//            )
//            Spacer(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(1.dp)
////                    .background(color = colorResource(R.color.background_color))
//            )
//            Spacer(
//                modifier = Modifier
//                .fillMaxWidth()
//                .height(4.dp)
//            )
//            Row {
                Text(
                    stringResource(R.string.product_quantity_) + "$productQuantity", maxLines = 1
//                    fontSize = 12.sp,
//                    fontWeight = FontWeight.SemiBold,
//                    color = colorResource(R.color.text_color)
                )
//                Text(
//                    "$productQuantity",
////                    fontSize = 12.sp,
////                    color = colorResource(R.color.text_color),
//                    maxLines = 1
//                )
//            }
//            Spacer(
//                modifier = Modifier
//                .fillMaxWidth()
//                .height(4.dp)
//            )
        }

    }
}