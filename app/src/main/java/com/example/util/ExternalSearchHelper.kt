package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

object ExternalSearchHelper {
    fun openGoogleSearch(context: Context, keyword: String) {
        val cleaned = keyword.trim()
        if (cleaned.isEmpty()) return
        val encoded = Uri.encode("$cleaned Japanese grammar meaning")
        val uri = Uri.parse("https://www.google.com/search?q=$encoded")
        launchBrowser(context, uri)
    }

    fun openYouTubeSearch(context: Context, keyword: String) {
        val cleaned = keyword.trim()
        if (cleaned.isEmpty()) return
        val encoded = Uri.encode("$cleaned Japanese lesson")
        val uri = Uri.parse("https://www.youtube.com/results?search_query=$encoded")
        launchBrowser(context, uri)
    }

    private fun launchBrowser(context: Context, uri: Uri) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "No browser app available to open link.", Toast.LENGTH_SHORT).show()
        }
    }
}
