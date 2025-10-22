package com.kotlin.internet_retrofit.data.remote

import com.kotlin.internet_retrofit.data.remote.dto.CharacterResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int = 1
    ): CharacterResponse
}