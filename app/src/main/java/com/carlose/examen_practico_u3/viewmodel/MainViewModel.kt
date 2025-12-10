package com.carlose.examen_practico_u3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.carlose.examen_practico_u3.data.CharacterRepository
import com.carlose.examen_practico_u3.data.local.FavoriteEntity
import com.carlose.examen_practico_u3.model.Character
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val repository: CharacterRepository) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<Character>>(emptyList())
    val searchResults: StateFlow<List<Character>> = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    val favoriteCharacters: StateFlow<List<FavoriteEntity>> = repository.favoriteCharacters
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedCharacter = MutableStateFlow<Character?>(null)
    val selectedCharacter: StateFlow<Character?> = _selectedCharacter.asStateFlow()

    init {
        searchCharacters("")
    }

    fun searchCharacters(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {

                val result = repository.getCharactersFromApi(if (query.isBlank()) null else query)
                _searchResults.value = result

            } catch (e: Exception) {

                _searchResults.value = emptyList()
                _errorMessage.value = "No se encontraron resultados."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun selectCharacter(character: Character) {
        _selectedCharacter.value = character
    }

    fun toggleFavorite(character: Character) {
        viewModelScope.launch {
            val currentFavorites = favoriteCharacters.value
            val exists = currentFavorites.any { it.id == character.id }

            if (exists) {
                val entity = FavoriteEntity(
                    id = character.id,
                    name = character.name,
                    status = character.status,
                    species = character.species,
                    image = character.image
                )
                repository.removeFavorite(entity)
            } else {
                repository.addFavorite(character)
            }
        }
    }

    fun removeFromFavorites(entity: FavoriteEntity) {
        viewModelScope.launch {
            repository.removeFavorite(entity)
        }
    }
}

class MainViewModelFactory(private val repository: CharacterRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}