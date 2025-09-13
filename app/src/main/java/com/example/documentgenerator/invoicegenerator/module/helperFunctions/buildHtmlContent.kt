package com.example.documentgenerator.invoicegenerator.module.helperFunctions

import android.annotation.SuppressLint
import android.content.Context
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.extensions.getImageBase64FromUriOrDrawable

@SuppressLint("DefaultLocale")
fun buildHtmlContent(
    context: Context,
    orderKey: String,
    customerName: String,
    customerAddress: String,
    customerContactNumber: String,
    note: String,
    items: List<OrderItem>,
    totalAmount: Double
): String {

    val formattedTotalAmount = String.format("%,.2f", totalAmount)

    val itemRows = items.joinToString("") {
        val price = it.price ?: 0.0
        val quantity = it.quantity ?: 0
        val total = price * quantity
        val formattedPrice = String.format("%,.2f", price)
        val formattedTotal = String.format("%,.2f", total)
        val productImage = it.productImageUri?.let { nameOrUri ->
            val base64Image = context.getImageBase64FromUriOrDrawable(nameOrUri)
            base64Image?.let {
                "<img src=\"data:image/png;base64,$it\" style=\"width:40px;height:40px;object-fit:cover;\" />"
            } ?: ""
        } ?: ""
        """
        <tr>
            <td style="text-align:center;">$productImage</td>
            <td>${it.description}</td>
            <td style="text-align:right;">$formattedPrice</td>
            <td style="text-align:right;">$quantity</td>
            <td style="text-align:right;">$formattedTotal</td>
        </tr>
        """.trimIndent()
    }

    return """
<html>
<head>
    <style>
        * {
            box-sizing: border-box;
        }
        body {
            font-family: sans-serif;
            margin: 0;
            padding: 26px;
            width: 100%;
        }
        h2 {
            text-align: center;
        }
        p {
            margin: 2px 0;
            font-size: 14px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 16px;
            table-layout: fixed;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
            font-size: 12px;
            word-break: break-word;
        }
        th {
            background-color: #f2f2f2;
        }
        th.image, td.image {
            width: 70px;
            text-align: center;
        }
        th.price, td.price,
        th.quantity, td.quantity,
        th.total, td.total {
            width: 80px;
            text-align: right;
        }
    </style>
</head>
<body>
    <h2>Invoice</h2>
    <p><strong>Order Key:</strong> $orderKey</p>
    <p><strong>Customer Name:</strong> $customerName</p>
    <p><strong>Customer Address:</strong> $customerAddress</p>
    <p><strong>Customer Contact Number:</strong> $customerContactNumber</p>
    <p><strong>Note:</strong> $note</p>

    <table>
        <tr>
            <th class="image">Image</th>
            <th>Description</th>
            <th class="price">Price</th>
            <th class="quantity">Qty</th>
            <th class="total">Total</th>
        </tr>
        $itemRows
    </table>

    <h3 style="text-align: right;">Total: $formattedTotalAmount</h3>
</body>
</html>
""".trimIndent()
}