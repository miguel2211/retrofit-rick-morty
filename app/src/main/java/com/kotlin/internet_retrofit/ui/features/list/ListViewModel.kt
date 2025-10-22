package com.kotlin.internet_retrofit.ui.features.list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kotlin.internet_retrofit.domain.repository.CharacterRepository
import kotlinx.coroutines.launch

class ListViewModel(
    private val characterRepository: CharacterRepository
) : ViewModel() {

    var state by mutableStateOf(ListScreenState())
        private set

    private var currentPage = 1

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        if (state.isLoading) return
        viewModelScope.launch {
            state = state.copy(isLoading = true)
            characterRepository.getCharacters(currentPage).onSuccess { characters ->
                state = state.copy(
                    characters = state.characters + characters,
                    isLoading = false
                )
                currentPage++
            }.onFailure {
                android.util.Log.e("ListViewModel", "Error loading characters", it)
                state = state.copy(isLoading = false, error = "Error al cargar los personajes")
            }
        }
    }
}