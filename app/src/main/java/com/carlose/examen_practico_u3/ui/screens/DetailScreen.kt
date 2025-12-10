package com.carlose.examen_practico_u3.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.carlose.examen_practico_u3.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val character by viewModel.selectedCharacter.collectAsState()
    val favorites by viewModel.favoriteCharacters.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Personaje") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        character?.let { char ->

            val isFavorite = favorites.any { it.id == char.id }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = char.image,
                    contentDescription = char.name,
                    modifier = Modifier
                        .size(250.dp)
                        .padding(bottom = 16.dp),
                    contentScale = ContentScale.Crop
                )

                Text(text = char.name, style = MaterialTheme.typography.headlineMedium)
                Text(text = "Especie: ${char.species}", style = MaterialTheme.typography.bodyLarge)
                Text(text = "Estado: ${char.status}", style = MaterialTheme.typography.bodyLarge)

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { viewModel.toggleFavorite(char) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFavorite) Color.Gray else Color.Red
                    )
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.FavoriteBorder else Icons.Default.Favorite,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isFavorite) "Quitar de Favoritos" else "Guardar en Favoritos")
                }
            }
        }
    }
}