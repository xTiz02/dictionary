package com.prd.ghviewer.data.model

import kotlinx.serialization.Serializable

@Serializable
data class DictionaryData(
    val word: String,
    val phonetics: List<Phonetic> = emptyList(),
    val meanings: List<Meaning> = emptyList()
)

@Serializable
data class Phonetic(
    val text: String? = null,
    val audio: String? = null
)

@Serializable
data class Meaning(
    val partOfSpeech : String,
    val definitions : List<Definition> = emptyList()
)

@Serializable
data class Definition(
    val definition : String,
    val example : String? = null
)