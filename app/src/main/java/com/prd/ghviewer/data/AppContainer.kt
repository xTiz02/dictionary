package com.prd.ghviewer.data

import com.prd.ghviewer.data.network.DictApiService
import com.prd.ghviewer.data.repo.DictRepository
import com.prd.ghviewer.data.repo.NetworkDictRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

import kotlin.jvm.java

interface AppContainer {
     val dictRepository: DictRepository
}
class DefaultAppContainer : AppContainer  {
    private val baseUrl =
        "https://api.dictionaryapi.dev/"

    val json = Json { ignoreUnknownKeys = true }

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory(MediaType.get("application/json")))
        .baseUrl(baseUrl)
        .build()

    private val retrofitService: DictApiService by lazy {
        retrofit.create(DictApiService::class.java)
    }

    override val dictRepository: DictRepository by lazy {
        NetworkDictRepository(retrofitService)
    }
}