package com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns

import androidx.compose.foundation.background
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.documentgenerator.R


@Composable
fun OrdersRowDesign(
    modifier: Modifier = Modifier,
    orderId: Int,
    companyName: String,
    customerId: Int,
    customerName: String,
    productId: Int,
    productName: String,
    quantity: Long
) {
    Card(
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(5.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = colorResource(R.color.main_color))
                .padding(start = 10.dp, end = 10.dp)
        ) {

            Spacer(modifier = Modifier.height(height = 4.dp))
            Row {
                Text(
                    stringResource(R.string.order_id_),
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "$orderId",
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp,
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color = colorResource(R.color.background_color))
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row {
                Text(
                    stringResource(R.string.company_name_),
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    companyName,
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color = colorResource(R.color.background_color))
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row {
                Text(
                    stringResource(R.string.customer_id_),
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "$customerId",
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp
                )
            }
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color = colorResource(R.color.background_color))
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
            Row {
                Text(
                    stringResource(R.string.customer_name_),
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    customerName,
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp
                )
            }
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color = colorResource(R.color.background_color))
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
            Row {
                Text(
                    stringResource(R.string.product_id_),
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "$productId",
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp
                )
            }
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color = colorResource(R.color.background_color))
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
            Row {
                Text(
                    stringResource(R.string.product_name_),
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    productName,
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp
                )
            }
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color = colorResource(R.color.background_color))
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
            Row {
                Text(
                    stringResource(R.string.quantity_),
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "$quantity",
                    color = colorResource(R.color.text_color),
                    fontSize = 12.sp
                )
            }
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            )
        }
    }
}