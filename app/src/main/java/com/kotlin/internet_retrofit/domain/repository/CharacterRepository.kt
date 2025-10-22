package com.kotlin.internet_retrofit.domain.repository

import com.kotlin.internet_retrofit.data.remote.dto.CharacterDto

interface CharacterRepository {
    suspend fun getCharacters(page: Int): Result<List<CharacterDto>>
}