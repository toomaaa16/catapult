package com.example.catapult.presentation.screens.profile

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.catapult.data.local.database.entities.QuizResultEntity

@Composable
fun ProfileScreen(
    onLogout: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    val context = LocalContext.current


    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ProfileContract.SideEffect.ShowToast -> { Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show() }
                is ProfileContract.SideEffect.LogoutSuccess -> onLogout()
            }
        }
    }

    ProfileContent(
        state = state,
        onLogout = { viewModel.setEvent(ProfileContract.UiEvent.Logout) }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileContent(
    state: ProfileContract.UiState,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Profil") }) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                ProfileBodyContent(state = state, onLogout = onLogout)
            }
        }
    }
}

@Composable
fun ProfileBodyContent(
    state: ProfileContract.UiState,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ime: ${state.name.orEmpty()}")
        Text("Nadimak: ${state.nickname.orEmpty()}")
        Text("Email: ${state.email.orEmpty()}")

        Text("Najbolji rezultat: ${"%.2f".format(state.bestScore)}")
        Text("Pozicija na leaderboard-u: ${state.leaderboardPosition ?: "N/A"}")

        Text("Istorija rezultata:", style = MaterialTheme.typography.titleMedium)

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 300.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.results) { result ->
                ResultItem(result)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Logout")
        }
    }
}

@Composable
fun ResultItem(result: QuizResultEntity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text("Rezultat: ${"%.2f".format(result.result)}")
            Text("Datum: ${formatTimestamp(result.createdAt)}")
            Text("Objavljen: ${if (result.published) "Da" else "Ne"}")
        }
    }
}

fun formatTimestamp(timestamp: Long): String {
    return java.text.SimpleDateFormat("dd.MM.yyyy HH:mm").format(java.util.Date(timestamp))
}
