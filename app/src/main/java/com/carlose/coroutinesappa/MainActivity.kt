package com.carlose.coroutinesappa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.carlose.coroutinesappa.presentation.navigation.NavManager
import com.carlose.coroutinesappa.ui.theme.CoroutinesAppATheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoroutinesAppATheme {
                NavManager()
            }
        }
    }
}
