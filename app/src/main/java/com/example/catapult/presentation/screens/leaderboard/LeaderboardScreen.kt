package com.example.catapult.presentation.screens.leaderboard


import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.catapult.data.remote.dto.QuizResultDto
import com.example.catapult.presentation.screens.leaderboard.LeaderboardContract

@Composable
fun LeaderboardScreen(
    onBackToHome: () -> Unit,
    viewModel: LeaderboardViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is LeaderboardContract.SideEffect.ShowToast -> { Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show() }
            }
        }
    }

    LeaderboardContent(state = state, onBackToHome = onBackToHome)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardContent(
    state: LeaderboardContract.UiState,
    onBackToHome: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Leaderboard") }) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                state.isLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                state.errorMessage != null -> Text(
                    text = state.errorMessage ?: "Greška",
                    modifier = Modifier.align(Alignment.Center)
                )
                else -> LeaderboardList(
                    state.results,
                    onBackToHome)
            }
        }
    }
}

@Composable
fun LeaderboardList(
    results: List<QuizResultDto>,
    onBackToHome: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(results.sortedByDescending { it.result }) { index, result ->
                Card(modifier = Modifier.fillMaxWidth(),
                     colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondary
                    )) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Global Rank: ${index + 1}")
                        Text(text = "Nickname: ${result.nickname}")
                        Text(text = "Score: ${"%.2f".format(result.result)}")
                    }
                }
            }
        }

        Button(
            onClick = onBackToHome,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 2.dp, bottom = 1.dp)
        ) {
            Text("Nazad")
        }
    }
}
