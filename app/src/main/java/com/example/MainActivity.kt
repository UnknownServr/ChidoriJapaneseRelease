package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.navigation.ChidoriApp
import com.example.ui.theme.ChidoriTheme
import com.example.ui.viewmodel.ChidoriViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ChidoriViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            val prefs by viewModel.preferences.collectAsStateWithLifecycle()
            ChidoriTheme(darkTheme = prefs.isDarkTheme) {
                ChidoriApp(viewModel = viewModel)
            }
        }
    }
}
