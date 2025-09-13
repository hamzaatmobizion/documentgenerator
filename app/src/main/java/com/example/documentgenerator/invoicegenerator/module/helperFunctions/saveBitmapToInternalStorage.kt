package com.example.documentgenerator.invoicegenerator.module.helperFunctions

import android.content.ContentResolver
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.net.Uri
import android.util.Log
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.content.ContextCompat
import java.io.File
import java.io.FileOutputStream

fun saveBitmapToInternalStorage(context: Context, bitmap: Bitmap): Uri {
    val filename = "product_${System.currentTimeMillis()}.png"
    val file = File(context.filesDir, filename)

    FileOutputStream(file).use { out ->
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
    }

    return Uri.fromFile(file)
}

fun loadImageBitmapFromUri(context: Context, uri: Uri): ImageBitmap? {
    val hasPersistedPermission = context.contentResolver.persistedUriPermissions.any { it.uri == uri && it.isReadPermission }
    Log.d("ImageLoader", "Has persisted permission for $uri : $hasPersistedPermission")

    return try {
        when (uri.scheme) {
            ContentResolver.SCHEME_ANDROID_RESOURCE -> {
                val resId = getResourceIdFromUri(context, uri)
                if (resId != 0) {
                    val drawable = ContextCompat.getDrawable(context, resId)
                    drawable?.let {
                        drawableToBitmap(it).asImageBitmap()
                    }
                } else null
            }
            ContentResolver.SCHEME_CONTENT, ContentResolver.SCHEME_FILE -> {
                context.contentResolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream)?.asImageBitmap()
                }
            }
            else -> {
                Log.e("ImageLoader", "Unsupported URI scheme: ${uri.scheme}")
                null
            }
        }
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}


fun getResourceIdFromUri(context: Context, uri: Uri): Int {
    val authority = uri.authority ?: return 0
    val res = context.packageManager.getResourcesForApplication(authority)
    val pathSegments = uri.pathSegments
    val resourceId = if (pathSegments.size == 2) {
        val type = pathSegments[0]
        val name = pathSegments[1]
        res.getIdentifier(name, type, authority)
    } else 0
    Log.d("ImageLoader", "getResourceIdFromUri: $resourceId for uri $uri")
    return resourceId
}
fun drawableToBitmap(drawable: Drawable): Bitmap {
    if (drawable is BitmapDrawable) {
        drawable.bitmap?.let { return it }
    }
    val width = drawable.intrinsicWidth.takeIf { it > 0 } ?: 1
    val height = drawable.intrinsicHeight.takeIf { it > 0 } ?: 1
    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    drawable.setBounds(0, 0, canvas.width, canvas.height)
    drawable.draw(canvas)
    return bitmap
}



