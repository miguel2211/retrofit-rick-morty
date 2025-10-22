package com.kotlin.internet_retrofit.ui.features.list

import com.kotlin.internet_retrofit.data.remote.dto.CharacterDto

data class ListScreenState(
    val characters: List<CharacterDto> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)