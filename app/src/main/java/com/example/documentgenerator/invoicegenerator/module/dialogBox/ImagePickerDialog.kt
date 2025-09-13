package com.example.documentgenerator.invoicegenerator.module.dialogBox

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import com.example.documentgenerator.invoicegenerator.module.helperFunctions.saveBitmapToInternalStorage

//@Composable
//fun ImagePickerDialog(
//    context: Context = LocalContext.current,
//    onDismiss: () -> Unit,
//    onImagePicked: (Uri?) -> Unit
//) {
//    val cameraPermission = Manifest.permission.CAMERA
//
//    // Camera launcher
//    val launcherCamera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
//        if (bitmap != null) {
//            val uri = saveBitmapToInternalStorage(context, bitmap)
//            onImagePicked(uri)
//        }
//        onDismiss()
//    }
//
////    // Gallery launcher
////    val launcherGallery = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
////        onImagePicked(uri)
////        onDismiss()
////    }
//    // Gallery launcher
//    val launcherGallery = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
//        uri?.let {
//            try {
//                context.contentResolver.takePersistableUriPermission(
//                    it,
//                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
//                )
//            } catch (e: SecurityException) {
//                e.printStackTrace()
//            }
//        }
//        onImagePicked(uri)
//        onDismiss()
//    }
//
//    // Permission launcher
//    val cameraPermissionLauncher = rememberLauncherForActivityResult(
//        ActivityResultContracts.RequestPermission()
//    ) { isGranted ->
//        if (isGranted) {
//            launcherCamera.launch()
//        } else {
//            Toast.makeText(context, "Camera permission is required", Toast.LENGTH_SHORT).show()
//        }
//    }
//
//
//    Dialog(onDismissRequest = onDismiss) {
//        Surface(
//            shape = RoundedCornerShape(16.dp),
//            color = MaterialTheme.colorScheme.surface,
//            tonalElevation = 8.dp,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 24.dp)
//        ) {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(vertical = 16.dp),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                TextButton(
//                    onClick = {
//                        if (ContextCompat.checkSelfPermission(context, cameraPermission)
//                            == PackageManager.PERMISSION_GRANTED
//                        ) {
//                            launcherCamera.launch()
//                        } else {
//                            cameraPermissionLauncher.launch(cameraPermission)
//                        }
//                    },
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    Text("Choose from camera", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
//                }
//
//                Divider()
//
//                TextButton(
//                    onClick = {
//                        launcherGallery.launch("image/*")
//                    },
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    Text("Choose from gallery", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
//                }
//
//                Divider()
//
//                TextButton(
//                    onClick = onDismiss,
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    Text("Cancel", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
//                }
//            }
//        }
//    }
//}


@Composable
fun ImagePickerDialog(
    context: Context = LocalContext.current,
    onDismiss: () -> Unit,
    onImagePicked: (Uri?) -> Unit
) {
    val cameraPermission = Manifest.permission.CAMERA
    val galleryPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        null // no gallery permission needed for older versions if using OpenDocument
    }

    // Camera launcher (take picture preview)
    val launcherCamera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) {
            val uri = saveBitmapToInternalStorage(context, bitmap)
            onImagePicked(uri)
        }
        onDismiss()
    }

    // Gallery launcher (using Storage Access Framework)
    val launcherGallery = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            try {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )
                Log.d("ImageLoader", "Persisted read permission for $it")
            } catch (e: SecurityException) {
                e.printStackTrace()
                Log.e("ImageLoader", "Failed to persist URI permission for $it")
            }
        }
        onImagePicked(uri)
        onDismiss()
    }

    // Camera permission launcher
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            launcherCamera.launch()
        } else {
            Toast.makeText(context, "Camera permission is required", Toast.LENGTH_SHORT).show()
        }
    }

    // Gallery permission launcher (only for Android 13+)
    val galleryPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            launcherGallery.launch(arrayOf("image/*"))
        } else {
            Toast.makeText(context, "Gallery permission is required", Toast.LENGTH_SHORT).show()
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TextButton(
                    onClick = {
                        if (ContextCompat.checkSelfPermission(context, cameraPermission) == PackageManager.PERMISSION_GRANTED) {
                            launcherCamera.launch()
                        } else {
                            cameraPermissionLauncher.launch(cameraPermission)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Choose from camera", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                }

                Divider()

                TextButton(
                    onClick = {
                        if (galleryPermission == null) {
                            // No permission needed on this Android version for gallery
                            launcherGallery.launch(arrayOf("image/*"))
                        } else {
                            // Need to check and request permission on Android 13+
                            if (ContextCompat.checkSelfPermission(context, galleryPermission) == PackageManager.PERMISSION_GRANTED) {
                                launcherGallery.launch(arrayOf("image/*"))
                            } else {
                                galleryPermissionLauncher.launch(galleryPermission)
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Choose from gallery", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                }

                Divider()

                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cancel", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

