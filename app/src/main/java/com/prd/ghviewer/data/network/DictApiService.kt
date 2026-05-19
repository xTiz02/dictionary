package com.prd.ghviewer.data.network

import com.prd.ghviewer.data.model.DictionaryData
import retrofit2.http.GET
import retrofit2.http.Part
import retrofit2.http.Path

interface DictApiService {
    @GET("api/v2/entries/en/{word}")
    suspend fun getDictionaryData(@Path(value = "word") word: String): List<DictionaryData>
}