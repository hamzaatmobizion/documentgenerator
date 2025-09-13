package com.example.documentgenerator.invoicegenerator.module.screens

import android.net.Uri
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.room.util.wrapMappedColumns
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.Product
import com.example.documentgenerator.invoicegenerator.module.dialogBox.ImagePickerDialog
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.loadImageBitmapFromUri
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.statusbarTransparent.SetStatusBarColor
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel
import kotlinx.coroutines.flow.firstOrNull


@Composable
fun AddProductScreen(
    navController: NavController,
    productId: Int?,
    productDataViewModel: ProductDataViewModel
) {
    var productName by remember { mutableStateOf("") }
    var productDescription by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var productQuantity by remember { mutableStateOf("") }
//    val selectedProduct by productDataViewModel.productData.collectAsState()
//    val isEditing = selectedProduct != null
    val isEditing = productId != null
    val selectedProduct by produceState<Product?>(initialValue = null, productId) {
        if (productId != null) {
            value = productDataViewModel.getProductById(productId).firstOrNull()
        }
    }

    val context = LocalContext.current
    val hideKeyboard = LocalFocusManager.current
    val showImagePickerDialog = remember { mutableStateOf(false) }
    var imageUri by rememberSaveable { mutableStateOf<Uri?>(null) }

    SetStatusBarColor(color = Color.White, darkIcons = true)
    BackHandler {
        productDataViewModel.updateSelectedProduct(null)
        navController.navigate(NavigationRoutes.homeScreen + "/1") {
//            popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
//            popUpTo(navController.graph.id)
            popUpTo(0)
            launchSingleTop = true
        }
//        navController.popBackStack()
    }

    // auto fill previous values for edit
    LaunchedEffect(selectedProduct?.productId) {
        if (selectedProduct != null) {
            productName = selectedProduct!!.productName
            productDescription = selectedProduct!!.productDescription
            productPrice = selectedProduct!!.price.toString()
            productQuantity = selectedProduct!!.productQuantity.toString()
            imageUri = selectedProduct!!.productImageUri?.let { Uri.parse(it) }
            Log.d("ImageDebug", "Loaded URI: ${selectedProduct!!.productImageUri?.let { Uri.parse(it) }}")

        } else {
            productName = ""
            productDescription = ""
            productPrice = ""
            productQuantity = ""
            imageUri = selectedProduct?.productImageUri?.let { Uri.parse(it) }


        }
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
//            .padding(top = 50.dp)
//            .background(color = colorResource(R.color.main_color))
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    hideKeyboard.clearFocus()
                })
            }
    ) {
        Text(
            if (isEditing) stringResource(R.string.edit_product_data) else stringResource(R.string.add_product_data),
//            color = colorResource(R.color.text_color),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 50.dp,),
//                .background(color = colorResource(R.color.main_color)),
            textAlign = TextAlign.Center
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
//                .background(color = colorResource(R.color.background_color))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
//                    .clickable { showImagePickerDialog.value = true },
                contentAlignment = Alignment.Center
            ) {
//                val imageBitmap = remember(imageUri) {
//                    val uri = try {
//                        Uri.parse(imageUri.toString())
//                    } catch (e: Exception) {
//                        null
//                    }
//                    uri?.let { loadImageBitmapFromUri(context, it) }
//                }
                val bitmap = imageUri?.let { loadImageBitmapFromUri(context, it) }
                Log.d("ImageLoader", "Loaded bitmap is null: ${bitmap == null}")
                val imageBitmap = remember(imageUri) {
                    imageUri?.let { loadImageBitmapFromUri(context, it) }
                }


                if (imageBitmap != null) {
                    Image(
                        bitmap = imageBitmap,
                        contentDescription = "Product Image",
                        modifier = Modifier
                            .size(200.dp)
                            .padding(top = 10.dp)
                            .clickable { showImagePickerDialog.value = true },
//                        contentScale = ContentScale.Crop
                    )
                } else {
                    Image(
                        painter = painterResource(R.drawable.baseline_upload_24),
                        contentDescription = "Default Image",
                        modifier = Modifier
                            .size(200.dp)
                            .padding(top = 10.dp)
                            .clickable { showImagePickerDialog.value = true }
                    )
                }




//                Image(
//                    painter = rememberAsyncImagePainter(
//                        model = imageUri.value ?: R.drawable.baseline_upload_24
//                    ),
//                    contentDescription = "Product Image",
//                    modifier = Modifier
//                        .width(200.dp)
//                        .height(200.dp)
//                        .padding(top = 10.dp)
//                        .clickable { showImagePickerDialog.value = true },
//                )
            }


            OutlinedTextField(
                value = productName,
                onValueChange = {
                    productName = it

                },
                label = {
                    Text(
                        stringResource(R.string.product_name),
//                        color = colorResource(R.color.text_color)
                    )
                }, maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp, start = 20.dp, end = 20.dp)

            )

            OutlinedTextField(
                value = productDescription, onValueChange = {
                    productDescription = it

                },
                label = {
                    Text(
                        stringResource(R.string.product_description),
//                        color = colorResource(R.color.text_color)
                    )
                }, maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp, start = 20.dp, end = 20.dp)
            )

            OutlinedTextField(
                value = productPrice, onValueChange = {
                    productPrice = it

                },
                label = {
                    Text(
                        stringResource(R.string.product_price),
//                        color = colorResource(R.color.text_color)
                    )
                }, maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp, start = 20.dp, end = 20.dp), placeholder = {
                    Text("e.g., 99.99", color = Color.LightGray)
                }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = productQuantity, onValueChange = {
                    productQuantity = it
                },
                label = {
                    Text(
                        stringResource(R.string.product_quantity),
//                        color = colorResource(R.color.text_color)
                    )
                }, maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp, start = 20.dp, end = 20.dp),
                placeholder = {
                    Text("0", color = Color.LightGray)
                }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
            )


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    onClick = {
                        hideKeyboard.clearFocus()
                        if (productName.isNotEmpty() && productDescription.isNotEmpty() && productPrice.isNotEmpty() && productQuantity.isNotEmpty()) {
                            if (isEditing) {
                                selectedProduct?.let {


                                    productDataViewModel.updateProductData(
                                        productId = it.productId,
                                        productName = productName,
                                        productDescription = productDescription,
                                        productPrice = productPrice.toFloat(),
                                        productQuantity = productQuantity.toLong(),
                                        productImageUri = imageUri.let { Uri.parse(it.toString()) }
                                    )
                                }
                            } else {

                                productDataViewModel.insertProductData(
                                    productName = productName,
                                    productDescription = productDescription,
                                    productPrice = productPrice.toDouble(),
                                    productQuantity = productQuantity.toLong(),
                                    productImageUri = imageUri?.let { Uri.parse(it.toString()) }
                                )
                            }
//                    Toast.makeText(context, "Product added", Toast.LENGTH_SHORT).show()
                            productDataViewModel.updateSelectedProduct(null)
                            navController.navigate(NavigationRoutes.homeScreen + "/1") {
//                        popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                                popUpTo(0)
                                launchSingleTop = true
                            }
//                    navController.popBackStack()
                        }
                    },
                    enabled = if (productName.isNotBlank() && productDescription.isNotBlank() && productPrice.isNotBlank() &&  productQuantity.isNotBlank()) true else false
//                    colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.main_color))
                ) {
                    Text(
                        text = if (isEditing) stringResource(R.string.update) else stringResource(R.string.add),
//                        color = colorResource(R.color.text_color)
                    )
                }
//            Spacer(modifier = Modifier.width(20.dp))
                if (isEditing) {
                    Button(
                        onClick = {
                            productDataViewModel.updateSelectedProduct(null)
                            selectedProduct?.let { productDataViewModel.deleteProduct(it.productId) }
                            navController.navigate(NavigationRoutes.homeScreen + "/1") {
//                    popUpTo(NavigationRoutes.homeScreen) { inclusive = true }
                                popUpTo(0)
                                launchSingleTop = true
                            }
//                navController.popBackStack()
                        },
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = colorResource(R.color.delete_button_color),
//                            contentColor = colorResource(R.color.text_color)
//                        )
                    ) {
                        Text(text = stringResource(R.string.delete))
                    }
                }
            }
            if (showImagePickerDialog.value) {
                ImagePickerDialog(onDismiss = {showImagePickerDialog.value = false}, onImagePicked = {uri ->
                    imageUri = uri
                })
            }
//            if (showImagePickerDialog.value) {
//                ImagePickerDialog(
//                    onDismiss = { showImagePickerDialog.value = false },
//                    onCameraClick = {
//                        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
//                            == PackageManager.PERMISSION_GRANTED
//                        ) {
//                            launcherCamera.launch()
//                        } else {
//                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
//                        }
//                    },
//                    onGalleryClick = {
//                        launcherGallery.launch("image/*")
//                    }
//                )
//            }
        }
    }
}
