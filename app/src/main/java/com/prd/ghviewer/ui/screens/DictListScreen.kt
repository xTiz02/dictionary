package com.prd.ghviewer.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.prd.ghviewer.data.model.DictionaryData
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prd.ghviewer.R

@Composable
fun DictListScreen(
    uiState: DictState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is DictState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
        is DictState.Success -> {
            DictListContent(data = uiState.data)
        }
        is DictState.Error -> ErrorScreen(
            retryAction = onRetry,
            modifier = modifier
        )
    }
}

@Composable
fun DictListContent(
    data: List<DictionaryData>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.padding(16.dp).fillMaxSize()
    ) {
        items(data.size) { index ->
            DictItem(data = data[index])
        }
    }
}

@Composable
fun DictItem(
    data: DictionaryData,
    modifier: Modifier = Modifier
) {
    print("DictItem: ${data}, phonetics: ${data.phonetics.size}, meanings: ${data.meanings.size}")
    val wordMeaning = data.meanings.firstOrNull()

    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = data.word,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(6.dp))

            Row() {
                Text(
                    text = data.phonetics.firstOrNull()?.text ?: "-",
                    color = Color.Black,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = wordMeaning?.partOfSpeech ?: "-",
                    color = Color.Black,
                    fontSize = 14.sp
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = wordMeaning?.definitions?.firstOrNull()?.definition ?: "-",
                fontSize = 16.sp,
                color = Color.Black
            )
        }
    }
}

@Composable
fun LoadingScreen(
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(id = R.drawable.loading_img),
        contentDescription = "Loading",
        modifier = modifier
    )
}

@Composable
fun ErrorScreen(
    retryAction : () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_connection_error),
            contentDescription = "Error"
        )
        Text(
            text = stringResource(R.string.loading_failed),
            style = MaterialTheme.typography.bodyMedium
        )
        Button(
            onClick = retryAction
        ) {
            Text(text = stringResource(R.string.retry))
        }
    }

}













