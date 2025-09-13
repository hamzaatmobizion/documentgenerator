package com.example.documentgenerator.invoicegenerator.module.helperFunctions.extensions

import android.annotation.SuppressLint
import android.content.ContentResolver
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.util.Base64
import android.util.Log
import androidx.core.content.ContextCompat
import java.io.ByteArrayOutputStream

// TODO: working fine with camera, gallery , and drawable
/*
fun Context.uriToBase64(uri: Uri): String? {
    return try {
        val inputStream = contentResolver.openInputStream(uri)
        val bytes = inputStream?.readBytes()
        inputStream?.close()
        if (bytes != null) Base64.encodeToString(bytes, Base64.DEFAULT) else null
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}
@SuppressLint("DiscouragedApi")
fun Context.getImageBase64FromUriOrDrawable(nameOrUri: String): String? {
    return try {
        val uri = Uri.parse(nameOrUri)
        when (uri.scheme) {
            ContentResolver.SCHEME_CONTENT,
            ContentResolver.SCHEME_FILE -> {
                uriToBase64(uri)
            }
            ContentResolver.SCHEME_ANDROID_RESOURCE -> {
                val segments = uri.pathSegments

                // Expecting format: android.resource://package/drawable/image_name
                if (segments.size >= 2 && segments[0] == "drawable") {
                    val drawableName = segments[1]
                    val resId = resources.getIdentifier(drawableName, "drawable", packageName)
                    if (resId != 0) {
                        drawableToBase64Correct(resId)
                    } else {
                        null
                    }
                } else {
                    null
                }
            }

            else -> {
                null
            }
        }
    } catch (e: Exception) {
        Log.e("ImageBase64", "Exception in Base64 conversion", e)
        null
    }
}



// Example updated drawableToBase64Correct:
fun Context.drawableToBase64Correct(drawableResId: Int): String? {
    return try {
        val drawable = ContextCompat.getDrawable(this, drawableResId) ?: return null
        val width = drawable.intrinsicWidth.takeIf { it > 0 } ?: 100
        val height = drawable.intrinsicHeight.takeIf { it > 0 } ?: 100
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        drawable.setBounds(0, 0, width, height)
        drawable.draw(canvas)
        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
        val byteArray = outputStream.toByteArray()
        outputStream.close()
        val base64 = Base64.encodeToString(byteArray, Base64.NO_WRAP)
        base64
    } catch (e: Exception) {
        null
    }
}
*/


@SuppressLint("DiscouragedApi")
fun Context.getImageBase64FromUriOrDrawable(nameOrUri: String): String? {
    return try {
        val uri = Uri.parse(nameOrUri)
        when (uri.scheme) {
            ContentResolver.SCHEME_CONTENT,
            ContentResolver.SCHEME_FILE -> {
                // From gallery/camera/file
                contentResolver.openInputStream(uri)?.use { input ->
                    val bytes = input.readBytes()
                    Base64.encodeToString(bytes, Base64.NO_WRAP)
                }
            }

            "android.resource" -> {
                // From drawable URI like: android.resource://your.package.name/drawable/ic_image
                val segments = uri.pathSegments
                if (segments.size >= 2 && segments[0] == "drawable") {
                    val drawableName = segments[1]
                    val resId = resources.getIdentifier(drawableName, "drawable", packageName)
                    if (resId != 0) drawableResToBase64(resId) else null
                } else {
                    null
                }
            }

            else -> {
                // Fallback: treat as drawable name if scheme is null
                if (uri.scheme == null) {
                    val resId = resources.getIdentifier(nameOrUri, "drawable", packageName)
                    if (resId != 0) drawableResToBase64(resId) else null
                } else {
                    null
                }
            }
        }
    } catch (e: Exception) {
        Log.e("ImageBase64", "Error converting image to Base64", e)
        null
    }
}

private fun Context.drawableResToBase64(resId: Int): String? {
    return try {
        val drawable = ContextCompat.getDrawable(this, resId) ?: return null
        val width = drawable.intrinsicWidth.takeIf { it > 0 } ?: 100
        val height = drawable.intrinsicHeight.takeIf { it > 0 } ?: 100
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        drawable.setBounds(0, 0, width, height)
        drawable.draw(canvas)

        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
        val byteArray = outputStream.toByteArray()
        outputStream.close()
        Base64.encodeToString(byteArray, Base64.NO_WRAP)
    } catch (e: Exception) {
        Log.e("ImageBase64", "Error converting drawable to Base64", e)
        null
    }
}

