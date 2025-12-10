package com.carlose.examen_practico_u3.data

import com.carlose.examen_practico_u3.model.Character
import com.carlose.examen_practico_u3.data.local.CharacterDao
import com.carlose.examen_practico_u3.data.local.FavoriteEntity
import com.carlose.examen_practico_u3.data.remote.RetrofitClient
import kotlinx.coroutines.flow.Flow

class CharacterRepository(private val dao: CharacterDao) {

    suspend fun getCharactersFromApi(query: String?): List<Character> {
        return RetrofitClient.api.getCharacters(query).results
    }

    val favoriteCharacters: Flow<List<FavoriteEntity>> = dao.getAllFavorites()

    suspend fun addFavorite(character: Character) {
        val entity = FavoriteEntity(
            id = character.id,
            name = character.name,
            status = character.status,
            species = character.species,
            image = character.image
        )
        dao.insertFavorite(entity)
    }

    suspend fun removeFavorite(entity: FavoriteEntity) {
        dao.deleteFavorite(entity)
    }
}