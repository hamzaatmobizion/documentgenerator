package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.SelectedProduct
import com.example.documentgenerator.invoicegenerator.module.generateUniqueKey.generateOrderKey
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.CustomersRowDesign
import com.example.documentgenerator.invoicegenerator.module.screens.rowDesigns.ProductsRowDesign
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel

@Preview
@Composable
fun AddOrderScreen() {
    var orderKey by remember { mutableStateOf("") }
    var customerNote by remember { mutableStateOf("") }
    var selectedCustomerName by remember { mutableStateOf("Customer Name") }
    val selectedProductItem = remember { mutableStateListOf<SelectedProduct>() }

    var selectedProductName by remember { mutableStateOf("name") }
    var selectedProductPrice by remember { mutableStateOf(0f) }
    var selectedProductQuantity by remember { mutableStateOf(0L) }
    var showCustomersDropDown by remember { mutableStateOf(false) }
    var addItemsDropDown by remember { mutableStateOf(false) }
    val hideKeyboard = LocalFocusManager.current

    LaunchedEffect(Unit) {
        orderKey = generateOrderKey()
    }
    Column (horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Top,modifier = Modifier
        .fillMaxSize()
//        .background(color = colorResource(R.color.main_color))
        .pointerInput(Unit) {
            detectTapGestures(onTap = {
                hideKeyboard.clearFocus()
            })
        }){
        Text("Add Order", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = colorResource(R.color.text_color), modifier = Modifier.padding(top = 40.dp, bottom = 20.dp))

        Column (modifier = Modifier
            .fillMaxSize()
//            .background(color = colorResource(R.color.background_color))
            .padding(top = 20.dp, start = 10.dp, end = 10.dp)){
//            Text("Order key : $orderKey", fontSize = 20.sp, color = colorResource(R.color.text_color), modifier = Modifier
//                .fillMaxWidth()
//                .background(color = colorResource(R.color.main_color))
//                .padding(10.dp))
            Row (verticalAlignment = Alignment.CenterVertically, modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp)
                .background(color = colorResource(R.color.main_color))){

            Text(selectedCustomerName, fontSize = 20.sp,textAlign = TextAlign.Start,
//                color = colorResource(R.color.text_color),
                modifier = Modifier
                .weight(.8f)
//                .background(color = colorResource(R.color.main_color))
                .padding(10.dp))
                IconButton(onClick = {
                    showCustomersDropDown =!showCustomersDropDown
                }) {
                    Icon(imageVector = if (showCustomersDropDown) Icons.Filled.ArrowDropUp else Icons.Filled.ArrowDropDown, contentDescription = "CustomerArrowDropDown",
//                        tint = colorResource(R.color.text_color)
                    )

                }
            }
            if (showCustomersDropDown){
                CustomersDropDown {
                    selectedCustomerName = it
                    showCustomersDropDown=false
                }
            }
            OutlinedTextField(
                value = customerNote,
                onValueChange = {customerNote=it},
                singleLine = true,
                textStyle = TextStyle(fontSize = 16.sp),
                label = {
                    Text("Note")
                },
                placeholder = {
                    Text("note optional...", color = Color.LightGray)
                },
//                colors = TextFieldDefaults.colors(
//                    focusedLabelColor = colorResource(R.color.text_color),
//                    unfocusedLabelColor = colorResource(R.color.text_color),
//                    focusedContainerColor = colorResource(R.color.background_color),
//                    unfocusedContainerColor = colorResource(R.color.main_color),
//                    focusedTextColor = colorResource(R.color.text_color),
//                    unfocusedTextColor = colorResource(R.color.text_color),
//                    focusedIndicatorColor = colorResource(R.color.text_color),
//                    unfocusedIndicatorColor = colorResource(R.color.background_color),
//                    cursorColor = colorResource(R.color.text_color)
//                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding()
            )

            Row (verticalAlignment = Alignment.CenterVertically, modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp)
//                .background(color = colorResource(R.color.main_color))
            ){
                Text("Add items", textAlign = TextAlign.Start, fontSize = 20.sp,
//                    color = colorResource(R.color.text_color),
                    modifier = Modifier
                    .weight(.8f)
                    .padding(10.dp))
                IconButton(onClick = {
                    addItemsDropDown = !addItemsDropDown }) {
                    Icon(imageVector = if(addItemsDropDown) Icons.Filled.ArrowDropUp else Icons.Filled.ArrowDropDown, contentDescription =  "add_items_drop_down",
//                        tint = colorResource(R.color.text_color)
                    )
                }
            }
            if (addItemsDropDown){

                AddItemsDropDown { name, price, quantity ->
                    selectedProductItem.add(SelectedProduct(name, price, quantity))
                    addItemsDropDown = false
                }
            }
            if (selectedProductItem.isNotEmpty()) {
                LazyColumn {
                    item {
                        ItemsHeaderDesign()
                    }
//                    items(selectedProductItem) { selectedProduct ->
//                        ItemsRowDesign(
//                            selectedItemName = selectedProduct.name,
//                            selectedItemPrice = selectedProduct.price,
//                            initialQuantity = selectedProduct.quantity
//                        )
//                    }
                    itemsIndexed(selectedProductItem) { index, selectedProduct ->
                        ItemsRowDesign(
                            selectedItemName = selectedProduct.name,
                            selectedItemPrice = selectedProduct.price,
                            initialQuantity = selectedProduct.quantity,
                            onQuantityChange = { newQty ->
                                selectedProductItem[index] = selectedProduct.copy(quantity = newQty)
                            },
                            onPriceChange = { newPrice ->
                                selectedProductItem[index] = selectedProduct.copy(price = newPrice)
                            }
                        )
                    }

                    item{
                        SaveItemsButton(onClick = {
                            saveOrder(orderKey, selectedCustomerName, customerNote, selectedProductItem.toList())
                        })
                    }
                }
            }
        }
    }
}


@Composable
fun CustomersDropDown(customerDataViewModel: CustomerDataViewModel = viewModel(), setSelectedCustomerName:(String)->Unit) {
    val customersList by customerDataViewModel.getAllCustomers()
        .collectAsStateWithLifecycle(emptyList())
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)
//        .background(color = colorResource(R.color.background_color))
        .padding(10.dp)) {
        LazyColumn {
            items(customersList) { customers ->
                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp))
                CustomersRowDesign(
                    customerName = customers.customerName,
                    customerAddress = customers.customerAddress,
                    customerContactNumber = customers.customerContactNumber,
                    onClick = {
                        setSelectedCustomerName(customers.customerName)
                    })
            }
        }
    }
}

@Composable
fun AddItemsDropDown(productDataViewModel: ProductDataViewModel= viewModel(), showSelectedItem:(String, Double, Long)->Unit){
    val productList by productDataViewModel.getAllProducts().collectAsStateWithLifecycle(emptyList())
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(300.dp)
//        .background(color = colorResource(R.color.background_color))
        .padding(10.dp)){
        LazyColumn {
            items(productList){products->
                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp))
                ProductsRowDesign(
                    productName = products.productName,
                    productDescription = products.productDescription,
                    productPrice = products.price,
                    productQuantity = products.productQuantity, onClick = {
                        showSelectedItem(products.productName, products.price, products.productQuantity)
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun ItemsHeaderDesign(){
    Box (modifier = Modifier.padding(top = 10.dp)
//        .background(color = Color.White)
    ){

        Row (modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp)){
            Text("Product Name", fontSize = 11.sp, modifier = Modifier.weight(.5f))
            Spacer(modifier = Modifier
                .width(1.dp)
                .height(13.dp)
//                .background(color = colorResource(R.color.main_color))
            )
            Text("Product Price", fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.weight(.25f))
            Spacer(modifier = Modifier
                .width(1.dp)
                .height(13.dp)
//                .background(color = colorResource(R.color.main_color))
            )
            Text("Quantity", fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.weight(.25f))
        }
    }
}
@Composable
fun ItemsRowDesign(
    selectedItemName: String,
    selectedItemPrice: Double,
    initialQuantity: Long,
    onQuantityChange: (Long) -> Unit,
    onPriceChange: (Double) -> Unit // New callback
) {
    var quantity by remember { mutableStateOf(initialQuantity.toString()) }
    var price by remember { mutableStateOf(selectedItemPrice.toString()) } // Track price as text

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
            Text(
                selectedItemName,
                fontSize = 11.sp,
                modifier = Modifier.weight(0.5f)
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
        }
    }
}


//
//@Composable
//fun ItemsRowDesign(
//    selectedItemName: String,
//    selectedItemPrice: Float,
//    initialQuantity: Long,
//    onQuantityChange: (Long) -> Unit
//
//) {
//    var quantity by remember { mutableStateOf(initialQuantity.toString()) }
//
//    Box(modifier = Modifier.background(Color.White)) {
//        Spacer(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(1.dp)
//                .background(color = colorResource(R.color.main_color))
//        )
//
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(36.dp)
//                .padding(horizontal = 4.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                selectedItemName,
//                fontSize = 11.sp,
//                modifier = Modifier.weight(0.5f)
//            )
//
//            Spacer(
//                modifier = Modifier
//                    .width(1.dp)
//                    .fillMaxHeight()
//                    .background(color = colorResource(R.color.main_color))
//            )
//
//            Text(
//                selectedItemPrice.toString(),
//                fontSize = 11.sp,
//                textAlign = TextAlign.Center,
//                modifier = Modifier.weight(0.25f)
//            )
//
//            Spacer(
//                modifier = Modifier
//                    .width(1.dp)
//                    .fillMaxHeight()
//                    .background(color = colorResource(R.color.main_color))
//            )
//
//            Row(
//                verticalAlignment = Alignment.CenterVertically,
//                modifier = Modifier.weight(0.25f),
//                horizontalArrangement = Arrangement.Center
//            ) {
////                IconButton(
////                    onClick = {
////                        val current = quantity.toLongOrNull() ?: 0L
////                        if (current > 0) quantity = (current - 1).toString()
////                    },
////                    modifier = Modifier.size(14.dp)
////                )
//                IconButton(onClick = {
//                    val current = quantity.toLongOrNull() ?: 0L
//                    val newQty = if (current > 0) current - 1 else 0
//                    quantity = newQty.toString()
//                    onQuantityChange(newQty)
//                },modifier = Modifier.size(14.dp))
//                {
//                    Icon(
//                        imageVector = Icons.Default.Remove,
//                        contentDescription = "Decrease",
//                        tint = Color.Black
//                    )
//                }
//
//                BasicTextField(
//                    value = quantity,
//                    onValueChange = {
//                        // Accept only digits
//                        if (it.all { char -> char.isDigit() }) {
//                            quantity = it
//                            onQuantityChange(it.toLongOrNull() ?: 0L)
//                        }
//                    },
//                    singleLine = true,
//                    textStyle = LocalTextStyle.current.copy(
//                        fontSize = 11.sp,
//                        color = Color.Black,
//                        textAlign = TextAlign.Center
//                    ),
//                    modifier = Modifier
//                        .width(40.dp)
//                        .padding(2.dp)
//                        .background(Color.White)
//                )
//
////                IconButton(
////                    onClick = {
////                        val current = quantity.toLongOrNull() ?: 0L
////                        quantity = (current + 1).toString()
////                    },
////                    modifier = Modifier.size(14.dp)
////                )
//                IconButton(onClick = {
//                    val current = quantity.toLongOrNull() ?: 0L
//                    val newQty = current + 1
//                    quantity = newQty.toString()
//                    onQuantityChange(newQty)
//                }, modifier = Modifier.size(14.dp))
//                {
//                    Icon(
//                        imageVector = Icons.Default.Add,
//                        contentDescription = "Increase",
//                        tint = Color.Black
//                    )
//                }
//            }
//        }
//    }
//}

@Composable
fun SaveItemsButton(onClick:()->Unit){
    Column (horizontalAlignment = Alignment.End, modifier = Modifier.fillMaxWidth()){

    Button(onClick = { onClick()},
//        colors = ButtonDefaults.buttonColors(
//        containerColor = colorResource(R.color.main_color)
//    )
    ) {
        Text("Save")
    }
    }
}


fun saveOrder(
    orderKey: String,
    customerName: String,
    note: String,
    items: List<SelectedProduct>
) {
    // Your logic here (e.g., insert into DB or send to backend)
}

