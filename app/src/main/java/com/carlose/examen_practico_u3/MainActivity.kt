package com.carlose.examen_practico_u3


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.room.Room
import com.carlose.examen_practico_u3.data.CharacterRepository
import com.carlose.examen_practico_u3.data.local.AppDatabase
import com.carlose.examen_practico_u3.ui.navigation.AppNavigation
import com.carlose.examen_practico_u3.viewmodel.MainViewModel
import com.carlose.examen_practico_u3.viewmodel.MainViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "rick-morty-db"
        ).build()

        val repository = CharacterRepository(db.characterDao())
        val viewModel: MainViewModel by viewModels { MainViewModelFactory(repository) }

        setContent {
            AppNavigation(viewModel = viewModel)
        }
    }
}