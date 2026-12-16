package com.vaditim.gallery

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.fragment.app.FragmentActivity
import com.vaditim.gallery.library.GalleryApp
import com.vaditim.gallery.media.MediaItem
import com.vaditim.gallery.viewer.ExternalViewer

// A FragmentActivity only because BiometricPrompt needs one to unlock Private.
class MainActivity : FragmentActivity() {

    // A photo handed in by another app (the camera's thumbnail, a file manager, a chat) opens on its own, without the library around it.
    private var externalUri by mutableStateOf<Uri?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
        )
        externalUri = readExternalUri(intent)
        setContent {
            val uri = externalUri
            if (uri != null) {
                ExternalViewer(uri = uri, mimeType = intent.type)
            } else if (isPicking(intent)) {
                GalleryApp(onPick = ::returnPicked)
            } else {
                GalleryApp()
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        externalUri = readExternalUri(intent)
    }

    private fun readExternalUri(intent: Intent): Uri? =
        if (intent.action == Intent.ACTION_MAIN || isPicking(intent)) null else intent.data

    // Another app asking for an image (a launcher choosing its wallpaper) gets the library, and the photo tapped goes back to it instead of opening.
    private fun isPicking(intent: Intent): Boolean = intent.action == Intent.ACTION_GET_CONTENT || intent.action == Intent.ACTION_PICK

    private fun returnPicked(item: MediaItem) {
        val result = Intent().setDataAndType(item.uri, item.mimeType).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        result.clipData = ClipData.newRawUri(item.name, item.uri)
        setResult(RESULT_OK, result)
        finish()
    }
}
