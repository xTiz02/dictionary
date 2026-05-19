package com.prd.ghviewer.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.prd.ghviewer.DictViewerApplication
import com.prd.ghviewer.data.model.DictionaryData
import com.prd.ghviewer.data.repo.DictRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface DictState {
    object Loading : DictState
    data class Success(val data: List<DictionaryData>) : DictState
    data class Error(val message: String) : DictState
}

data class WordUiState(
    val word: String = "",
    val isEntryValid: Boolean = false,
    val errorMessage: String? = null
)

class DictViewModel(
    private val dictionaryRepository: DictRepository
) : ViewModel() {

    private val _wordUiState = MutableStateFlow(WordUiState())
    val wordUiState: StateFlow<WordUiState> = _wordUiState.asStateFlow()

    private val _uiState: MutableStateFlow<DictState> = MutableStateFlow(DictState.Loading)
    val uiState: StateFlow<DictState> = _uiState.asStateFlow()

    fun getResults() {
        viewModelScope.launch {
            if (!validateInput()) {
                return@launch
            }

            try {
                val dictData = dictionaryRepository.getResults(wordUiState.value.word)
                _uiState.update {
                    DictState.Success(dictData)
                }
            } catch (e: IOException) {
                _uiState.update {
                    DictState.Error("Network error: ${e.message}")
                }
            } catch (e: HttpException) {
                _uiState.update {
                    DictState.Error("HTTP error: ${e.message}")
                }
            }
        }
    }

    fun updateWord(word: String) {
        _wordUiState.update {
            it.copy(word = word, isEntryValid = validateInput(word))
        }
    }

    fun validateInput(
        word: String = wordUiState.value.word
    ): Boolean {
        val regex = Regex("^[a-zA-Z ]+$")
        val isValid = true

        if (word.isBlank()) {
            _wordUiState.update {
                it.copy(errorMessage = "Word cannot be blank")
            }
            return false
        }

        if (!regex.matches(word)) {
            _wordUiState.update {
                it.copy(errorMessage = "Only letters and spaces are allowed")
            }
            return false
        }

        _wordUiState.update {
            it.copy(errorMessage = null)
        }

        return isValid
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as DictViewerApplication)
                val dictRepo = application.container.dictRepository
                DictViewModel(dictionaryRepository = dictRepo)
            }
        }
    }
}