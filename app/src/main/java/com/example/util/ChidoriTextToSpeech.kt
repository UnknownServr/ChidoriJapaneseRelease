package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class ChidoriTextToSpeech(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private val appContext = context.applicationContext

    init {
        tts = TextToSpeech(appContext, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.JAPANESE)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("ChidoriTTS", "Japanese language is not supported or missing data.")
            } else {
                isInitialized = true
            }
        } else {
            Log.e("ChidoriTTS", "Initialization failed.")
        }
    }

    fun speak(text: String) {
        val cleaned = text.trim()
        if (cleaned.isEmpty()) return

        // Detect if the text contains Japanese characters (Hiragana, Katakana, or Kanji)
        val hasJapanese = cleaned.any { ch ->
            ch in '\u3040'..'\u309F' || // Hiragana
            ch in '\u30A0'..'\u30FF' || // Katakana
            ch in '\u4E00'..'\u9FFF'    // Kanji
        }

        val locale = if (hasJapanese) Locale.JAPANESE else Locale.US

        try {
            tts?.setLanguage(locale)
            tts?.speak(cleaned, TextToSpeech.QUEUE_FLUSH, null, null)
        } catch (e: Exception) {
            Log.e("ChidoriTTS", "Error speaking text: ${e.message}", e)
        }
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {}
        tts = null
        isInitialized = false
    }
}
