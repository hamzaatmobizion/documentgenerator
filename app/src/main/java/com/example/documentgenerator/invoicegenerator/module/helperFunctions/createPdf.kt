package com.example.documentgenerator.invoicegenerator.module.helperFunctions

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.net.Uri
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.documentgenerator.invoicegenerator.module.dataclasses.OrderItem
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.extensions.getImageBase64FromUriOrDrawable
import java.io.File



// TODO:  create pdf without html working fine
// -------------> create pdf without html working fine
//fun createPdf(
//    context: Context,
//    fileName: String,
//    orderKey: String,
//    customerName: String,
//    note: String,
//    items: List<OrderItem>,
//    totalAmount: Double
//) {
//    val pdfDocument = PdfDocument()
//    val paint = Paint().apply {
//        textSize = 12f
//    }
//    val titlePaint = Paint().apply {
//        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
//        textSize = 16f
//    }
//
//    val pageWidth = 595
//    val pageHeight = 842
//    val lineSpacing = 20
//    val startX = 20
//    val maxY = pageHeight - 40
//
//    var pageNumber = 1
//    var y = 50
//    var page = pdfDocument.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
//    var canvas = page.canvas
//
//    // Draw header only on the first page
//    canvas.drawText("Invoice", 240f, y.toFloat(), titlePaint)
//    y += lineSpacing
//    canvas.drawText("Order Key: $orderKey", startX.toFloat(), y.toFloat(), paint)
//    y += lineSpacing
//    canvas.drawText("Customer Name: $customerName", startX.toFloat(), y.toFloat(), paint)
//    y += lineSpacing
//    canvas.drawText("Note: $note", startX.toFloat(), y.toFloat(), paint)
//    y += lineSpacing * 2
//    canvas.drawText("Items:", startX.toFloat(), y.toFloat(), titlePaint)
//    y += lineSpacing
//
//    for ((index, item) in items.withIndex()) {
//        val itemText = "${item.description} | ${item.price} x ${item.quantity} = ${(item.price ?: 0.0) * (item.quantity ?: 0)}"
//
//        if (y + lineSpacing > maxY) {
//            // Finish current page and start new one
//            pdfDocument.finishPage(page)
//            pageNumber++
//            page = pdfDocument.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
//            canvas = page.canvas
//            y = 50 // Reset Y for new page (but skip header)
//        }
//
//        canvas.drawText(itemText, startX.toFloat(), y.toFloat(), paint)
//        y += lineSpacing
//    }
//
//    // Add total amount
//    if (y + lineSpacing > maxY) {
//        pdfDocument.finishPage(page)
//        pageNumber++
//        page = pdfDocument.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
//        canvas = page.canvas
//        y = 50
//    }
//
//    y += lineSpacing
//    canvas.drawText("Total Amount: $totalAmount", startX.toFloat(), y.toFloat(), titlePaint)
//    pdfDocument.finishPage(page)
//
//    // Save PDF
//    val file = File(context.getExternalFilesDir(null), fileName)
//    pdfDocument.writeTo(FileOutputStream(file))
//    pdfDocument.close()
//
//    Toast.makeText(context, "PDF saved at: ${file.absolutePath}", Toast.LENGTH_LONG).show()
//}


fun createPdf(
    activity: Activity,
    fileName: String,
    orderKey: String,
    customerName: String,
    customerAddress: String,
    customerContactNumber: String,
    note: String,
    items: List<OrderItem>,
    totalAmount: Double,
    onFinished: (File?) -> Unit
) {
    val context = activity

    // Create a WebView instance
    val webView = WebView(context).apply {
        settings.javaScriptEnabled = false
    }

    // Build HTML content
    val htmlContent = buildHtmlContent(
        context,
        orderKey,
        customerName,
        customerAddress,
        customerContactNumber,
        note,
        items,
        totalAmount
    )

    webView.webViewClient = object : WebViewClient() {
        override fun onPageFinished(view: WebView?, url: String?) {
            // Once page is loaded, start print job
            createWebPrintJob(activity, webView, fileName, onFinished)
        }
    }

    webView.loadDataWithBaseURL(
        null,
        htmlContent,
        "text/HTML",
        "UTF-8",
        null
    )
}

private fun createWebPrintJob(
    activity: Activity,
    webView: WebView,
    fileNameWithoutExtension: String,
    onFinished: (File?) -> Unit
) {
    val printManager = activity.getSystemService(Context.PRINT_SERVICE) as PrintManager

    // Job name shown in print services
    val fileName = fileNameWithoutExtension

    val printAdapter: PrintDocumentAdapter = webView.createPrintDocumentAdapter(fileName)

    val attributes = PrintAttributes.Builder()
        .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
        .setResolution(PrintAttributes.Resolution("pdf", "pdf", 300, 300))
        .setMinMargins(PrintAttributes.Margins.NO_MARGINS)
        .build()

    // Use a temporary file to write PDF
    val pdfFile = File(activity.getExternalFilesDir(null), "$fileNameWithoutExtension.pdf")

    // Because PrintManager.print opens system print dialog normally,
    // We want a direct write to file. So we create a custom adapter wrapper:
    val filePrintAdapter = object : PrintDocumentAdapter() {
        override fun onLayout(
            oldAttributes: PrintAttributes?,
            newAttributes: PrintAttributes,
            cancellationSignal: android.os.CancellationSignal,
            layoutResultCallback: LayoutResultCallback,
            extras: android.os.Bundle?
        ) {
            // Call through to the webView's adapter
            printAdapter.onLayout(
                oldAttributes,
                newAttributes,
                cancellationSignal,
                layoutResultCallback,
                extras
            )
        }

        override fun onWrite(
            pages: Array<android.print.PageRange>,
            destination: android.os.ParcelFileDescriptor,
            cancellationSignal: android.os.CancellationSignal,
            writeResultCallback: WriteResultCallback
        ) {
            // Delegate write to webView's adapter
            printAdapter.onWrite(pages, destination, cancellationSignal, writeResultCallback)
        }

        override fun onFinish() {
            super.onFinish()
            // Optionally do something when done
        }
    }

    // Now perform the print job
    printManager.print(fileName, filePrintAdapter, attributes)

    // Because the PrintManager approach does not give direct callback when file is saved,
    // you might need to wait and check file existence. Here’s a simplistic delayed callback:

    // Polling / delay to wait for PDF to be generated
    // Note: in some Android versions, file is not saved automatically to your file;
    // Print dialog may ask user to choose location; some device behaviors vary.

    // After some delay, check if file exists
    android.os.Handler(activity.mainLooper).postDelayed({
        if (pdfFile.exists()) {
            onFinished(pdfFile)
        } else {
            onFinished(null)
        }
    }, 2000) // 2 seconds delay (may need adjustment)
}
//@SuppressLint("DefaultLocale")
//fun buildHtmlContent(
//    context: Context,
//    orderKey: String,
//    customerName: String,
//    customerAddress: String,
//    customerContactNumber: String,
//    note: String,
//    items: List<OrderItem>,
//    totalAmount: Double
//): String {
//
//    val formattedTotalAmount = String.format("%,.2f", totalAmount)
//
//    val itemRows = items.joinToString("") {
//        val price = it.price ?: 0.0
//        val quantity = it.quantity ?: 0
//        val total = price * quantity
//        val formattedPrice = String.format("%,.2f", price)
//        val formattedTotal = String.format("%,.2f", total)
//        val productImage = it.productImageUri?.let { nameOrUri ->
//            val base64Image = context.getImageBase64FromUriOrDrawable(nameOrUri)
//            base64Image?.let {
//                "<img src=\"data:image/png;base64,$it\" style=\"width:40px;height:40px;object-fit:cover;\" />"
//            } ?: ""
//        } ?: ""
//        """
//        <tr>
//            <td style="text-align:center;">$productImage</td>
//            <td>${it.description}</td>
//            <td style="text-align:right;">$formattedPrice</td>
//            <td style="text-align:right;">$quantity</td>
//            <td style="text-align:right;">$formattedTotal</td>
//        </tr>
//        """.trimIndent()
//    }
//
//    return """
//<html>
//<head>
//    <style>
//        * {
//            box-sizing: border-box;
//        }
//        body {
//            font-family: sans-serif;
//            margin: 0;
//            padding: 26px;
//            width: 100%;
//        }
//        h2 {
//            text-align: center;
//        }
//        p {
//            margin: 2px 0;
//            font-size: 14px;
//        }
//        table {
//            width: 100%;
//            border-collapse: collapse;
//            margin-top: 16px;
//            table-layout: fixed;
//        }
//        th, td {
//            border: 1px solid #ddd;
//            padding: 8px;
//            font-size: 12px;
//            word-break: break-word;
//        }
//        th {
//            background-color: #f2f2f2;
//        }
//        th.image, td.image {
//            width: 70px;
//            text-align: center;
//        }
//        th.price, td.price,
//        th.quantity, td.quantity,
//        th.total, td.total {
//            width: 80px;
//            text-align: right;
//        }
//    </style>
//</head>
//<body>
//    <h2>Invoice</h2>
//    <p><strong>Order Key:</strong> $orderKey</p>
//    <p><strong>Customer Name:</strong> $customerName</p>
//    <p><strong>Customer Address:</strong> $customerAddress</p>
//    <p><strong>Customer Contact Number:</strong> $customerContactNumber</p>
//    <p><strong>Note:</strong> $note</p>
//
//    <table>
//        <tr>
//            <th class="image">Image</th>
//            <th>Description</th>
//            <th class="price">Price</th>
//            <th class="quantity">Qty</th>
//            <th class="total">Total</th>
//        </tr>
//        $itemRows
//    </table>
//
//    <h3 style="text-align: right;">Total: $formattedTotalAmount</h3>
//</body>
//</html>
//""".trimIndent()
//}

// TODO: working fine without image
/*
//@SuppressLint("DefaultLocale")
//fun buildHtmlContent(
//    orderKey: String,
//    customerName: String,
//    customerAddress: String,
//    customerContactNumber: String,
//    note: String,
//    items: List<OrderItem>,
//    totalAmount: Double
//): String {
//    val formattedTotalAmount = String.format("%,.2f",totalAmount)
////    val itemRows = items.joinToString("") {
////        val price = it.price ?: 0.0
////        val quantity = it.quantity ?: 0
////        val total = price * quantity
////        val formattedPrice = String.format("%,.2f", price)
////        val formattedTotal = String.format("%,.2f", total)
////        val productImage = it.productImageUri?.let { uri ->
////            "<img src=\"$uri\" style=\"width:40px;height:40px;object-fit:cover;\" />"
////        } ?: ""
////        """
////    <tr>
////        <td>${it.description}</td>
////        <td style="width: 80px;">$formattedPrice</td>
////        <td style="width: 80px;">$quantity</td>
////        <td style="width: 100px;">$formattedTotal</td>
////    </tr>
////    """.trimIndent()
////    }
//    val itemRows = items.joinToString("") {
//        val price = it.price ?: 0.0
//        val quantity = it.quantity ?: 0
//        val total = price * quantity
//        val formattedPrice = String.format("%,.2f", price)
//        val formattedTotal = String.format("%,.2f", total)
//        val productImage = it.productImageUri?.let { uri ->
//            "<img src=\"$uri\" style=\"width:40px;height:40px;object-fit:cover;\" />"
//        } ?: ""
//        """
//    <tr>
//        <td>
//        $productImage<br />
//        ${it.description}
//    </td>
//        <td style="width: 80px;">$formattedPrice</td>
//        <td style="width: 80px;">$quantity</td>
//        <td style="width: 100px;">$formattedTotal</td>
//    </tr>
//    """.trimIndent()
//    }
//
//    return """
//<html>
//<head>
//    <style>
//        * {
//            box-sizing: border-box;
//        }
//        body {
//            font-family: sans-serif;
//            margin: 0;
//            padding: 26px;
//            width: 100%;
//            box-sizing: border-box;
//        }
//        h2 {
//            text-align: center;
//        }
//         p {
//        margin: 2px 0; /* Decreased space between lines */
//        font-size: 14px;
//        }
//        table {
//            width: 100%;
//            border-collapse: collapse;
//            margin-top: 16px;
//            table-layout: fixed;
//        }
//        th, td {
//            border: 1px solid #ddd;
//            padding: 8px;
//            text-align: left;
//            font-size: 12px;
//            word-break: break-word;
//        }
//        th {
//            background-color: #f2f2f2;
//        }
//        th.price, td.price {
//            width: 80px;
//        }
//        th.quantity, td.quantity {
//            width: 80px;
//        }
//        th.total, td.total {
//            width: 100px;
//        }
//    </style>
//</head>
//<body>
//    <h2>Invoice</h2>
//    <p><strong>Order Key:</strong> $orderKey</p>
//    <p><strong>Customer Name:</strong> $customerName</p>
//    <p><strong>Customer Address:</strong> $customerAddress</p>
//    <p><strong>Customer Contact Number:</strong> $customerContactNumber</p>
//    <p><strong>Note:</strong> $note</p>
//    <table>
//        <tr>
//            <th>Description & Image</th>
//            <th class="price">Price</th>
//            <th class="quantity">Quantity</th>
//            <th class="total">Total</th>
//        </tr>
//        $itemRows
//    </table>
//    <h3 style="text-align: right;">Total: $formattedTotalAmount</h3>
//</body>
//</html>
//""".trimIndent()
//}

*/
