package com.kotlin.internet_retrofit.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.kotlin.internet_retrofit.data.remote.RickAndMortyApi
import com.kotlin.internet_retrofit.domain.repository.CharacterRepository
import com.kotlin.internet_retrofit.domain.repository.CharacterRepositoryImpl
import com.kotlin.internet_retrofit.ui.features.list.ListViewModel
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.kotlin.internet_retrofit.data.remote.AuthInterceptor
import com.kotlin.internet_retrofit.data.remote.CachingInterceptor
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

object RetrofitModule {
    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    private var appContext: android.content.Context? = null

    private val json by lazy { Json { ignoreUnknownKeys = true } }

    private val converterFactory by lazy {
        json.asConverterFactory("application/json".toMediaType())
    }

    private val okHttpClient by lazy {
        okhttp3.OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor())
            .addInterceptor(CachingInterceptor(requireContext()))
            .build()
    }

    val api: RickAndMortyApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(converterFactory)
            .build()
            .create(RickAndMortyApi::class.java)
    }

    fun init(context: android.content.Context) {
        appContext = context.applicationContext
    }

    fun provideApi(): RickAndMortyApi = api

    private fun requireContext(): android.content.Context {
        return appContext ?: error("RetrofitModule.init(context) must be called before accessing the API.")
    }
}

object RepositoryModule {
    private val characterRepository: CharacterRepository by lazy {
        CharacterRepositoryImpl(RetrofitModule.provideApi())
    }

    fun provideCharacterRepository(): CharacterRepository = characterRepository
}

class ListViewModelFactory(
    private val characterRepository: CharacterRepository = RepositoryModule.provideCharacterRepository()
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ListViewModel(characterRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
