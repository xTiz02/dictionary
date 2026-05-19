package com.prd.ghviewer.data.repo

import com.prd.ghviewer.data.model.DictionaryData
import com.prd.ghviewer.data.network.DictApiService


interface DictRepository {
    suspend fun getResults(word : String): List<DictionaryData>
}

class NetworkDictRepository(
    private val dictApiService: DictApiService
) : DictRepository {
    override suspend fun getResults(word : String): List<DictionaryData> {
        return dictApiService.getDictionaryData(word)
    }
}