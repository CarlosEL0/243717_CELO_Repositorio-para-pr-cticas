package com.carlose.examen_practico_u3.data.remote

import com.carlose.examen_practico_u3.model.CharacterResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(@Query("name") name: String?): CharacterResponse
}