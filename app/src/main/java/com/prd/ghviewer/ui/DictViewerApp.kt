package com.prd.ghviewer.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.prd.ghviewer.ui.screens.DictListScreen
import com.prd.ghviewer.ui.screens.DictViewModel
import androidx.compose.runtime.getValue
import com.prd.ghviewer.ui.screens.DictState
import com.prd.ghviewer.ui.screens.WordUiState

@Composable
fun DictViewerApp(
    dictViewModel: DictViewModel = viewModel(factory = DictViewModel.Factory)
) {
    val wordUiState by dictViewModel.wordUiState.collectAsState()
    val uiState by dictViewModel.uiState.collectAsState()

    DictViewerAppContent(
        wordUiState = wordUiState,
        uiState = uiState,
        onWordChange = { dictViewModel.updateWord(it) },
        onSearchClick = { dictViewModel.getResults() }
    )
}

@Composable
fun DictViewerAppContent(
    wordUiState: WordUiState,
    uiState: DictState,
    onWordChange: (String) -> Unit,
    onSearchClick: () -> Unit
) {
    Scaffold(
        topBar = {
            DictViewerTopBar()
        }) { innerPadding ->
        Surface(
            modifier = Modifier.fillMaxSize()
//                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier.padding(innerPadding)
            ) {
                OutlinedTextField(
                    value = wordUiState.word,
                    onValueChange = onWordChange,
                    label = { Text("Enter a word") },
                    trailingIcon = {
                        IconButton(
                            onClick = onSearchClick
                        ) {
                            Icon(Icons.Default.Search,
                                contentDescription = null,
                                tint = Color.Red)
                        }
                    },
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                )
                //Search input Error message display
                Text(
                    text = wordUiState.errorMessage ?: "",
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
                // Display the dictionary results
                DictListScreen(
                    uiState = uiState,
                    onRetry = onSearchClick
                )
            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictViewerTopBar() {
    TopAppBar(
        title = {
            Text(
                text = "My Dictionary",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Blue
        )
    )
}

@Preview(showBackground = true)
@Composable
fun DictViewerAppPreview() {
    DictViewerAppContent(
        wordUiState = WordUiState(word = "Hello"),
        uiState = DictState.Success(emptyList()),
        onWordChange = {},
        onSearchClick = {}
    )
}
