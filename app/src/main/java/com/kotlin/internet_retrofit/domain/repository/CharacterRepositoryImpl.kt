package com.kotlin.internet_retrofit.domain.repository

import com.kotlin.internet_retrofit.data.remote.RickAndMortyApi
import com.kotlin.internet_retrofit.data.remote.dto.CharacterDto
import com.kotlin.internet_retrofit.domain.repository.CharacterRepository

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi
) : CharacterRepository {
    override suspend fun getCharacters(page: Int): Result<List<CharacterDto>> {
        return try {
            val response = api.getCharacters(page)
            Result.success(response.results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}