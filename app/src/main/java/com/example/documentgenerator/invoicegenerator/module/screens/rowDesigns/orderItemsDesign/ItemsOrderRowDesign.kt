package com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.orderItemsDesign

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ItemsOrderRowDesign(
    selectedItemId:Int,
    selectedItemName: String,
    selectedItemPrice: Double,
    initialQuantity: Long,
    onQuantityChange: (Long) -> Unit,
    onPriceChange: (Double) -> Unit // New callback
) {
    var quantity by remember { mutableStateOf(initialQuantity.toString()) }
    var price by remember { mutableStateOf(selectedItemPrice.toString()) } // Track price as text
    val hideKeyboard = LocalFocusManager.current
    val total = (price.toDoubleOrNull() ?: 0.0) * (quantity.toLongOrNull() ?: 0L)

    Box(
//        modifier = Modifier.background(Color.White)
    ) {
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
//                .background(color = colorResource(R.color.main_color))
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
//            Text(
//                selectedItemId.toString(),
//                fontSize = 11.sp,
//                modifier = Modifier.weight(0.25f)
//            )
//            Spacer(
//                    modifier = Modifier
//                        .width(1.dp)
//                        .fillMaxHeight()
//                        .background(color = colorResource(R.color.main_color))
//                    )
            Text(
                selectedItemName,
                fontSize = 11.sp,
                maxLines = 2,
                modifier = Modifier.weight(0.5f).padding(top = 5.dp)
            )

            Spacer(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight()
//                    .background(color = colorResource(R.color.main_color))
            )

            // Editable price field
            BasicTextField(
                value = price,
                onValueChange = {
                    // Accept only valid Float input
                    if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*\$"))) {
                        price = it
                        onPriceChange((it.toFloatOrNull() ?: 0f).toDouble())
                    }
                },
                singleLine = true,
                textStyle = LocalTextStyle.current.copy(
                    fontSize = 11.sp,
//                    color = Color.Black,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier
                    .weight(0.25f)
                    .padding(horizontal = 2.dp)
//                    .background(Color.White)
            )

            Spacer(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight()
//                    .background(color = colorResource(R.color.main_color))
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(0.25f),
                horizontalArrangement = Arrangement.Center
            ) {
                IconButton(
                    onClick = {
                        hideKeyboard.clearFocus()
                        val current = quantity.toLongOrNull() ?: 0L
                        val newQty = if (current > 0) current - 1 else 0
                        quantity = newQty.toString()
                        onQuantityChange(newQty)
                    },
                    modifier = Modifier.size(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = "Decrease",
//                        tint = Color.Black
                    )
                }

                BasicTextField(
                    value = quantity,
                    onValueChange = {
                        if (it.all { char -> char.isDigit() }) {
                            quantity = it
                            onQuantityChange(it.toLongOrNull() ?: 0L)
                        }
                    },
                    singleLine = true,
                    textStyle = LocalTextStyle.current.copy(
                        fontSize = 11.sp,
//                        color = Color.Black,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .width(40.dp)
                        .padding(2.dp)
//                        .background(Color.White)
                )

                IconButton(
                    onClick = {
                        hideKeyboard.clearFocus()
                        val current = quantity.toLongOrNull() ?: 0L
                        val newQty = current + 1
                        quantity = newQty.toString()
                        onQuantityChange(newQty)
                    },
                    modifier = Modifier.size(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Increase",
//                        tint = Color.Black
                    )
                }
            }
            Spacer(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight()
//                    .background(color = colorResource(R.color.main_color))
            )
            Text(
                "%.2f".format(total),
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.25f)
            )

        }
    }
}