package com.carlose.cuartitosaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.carlose.cuartitosaapp.viewmodel.StudentViewModel
import com.carlose.cuartitosaapp.presentation.navegation.NavManager
import com.carlose.cuartitosaapp.ui.theme.CuartitosA_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val studentViewModel = ViewModelProvider(this)[StudentViewModel::class.java]
        enableEdgeToEdge()
        setContent {
            CuartitosA_appTheme {
                NavManager(studentViewModel)
            }
        }
    }
}

