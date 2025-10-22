package com.kotlin.internet_retrofit.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CharacterResponse(
    val results: List<CharacterDto>
)