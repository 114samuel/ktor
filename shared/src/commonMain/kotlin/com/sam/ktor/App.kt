package com.sam.ktor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sam.ktor.domain.User
import com.sam.ktor.networking.createHttpClient
import com.sam.ktor.networking.getHttpClientEngine
import com.sam.ktor.repository.UserRepository

@Composable
fun App() {
    val client = remember { createHttpClient(getHttpClientEngine()) }
    val repository = remember { UserRepository(client) }

    // Ensure the client is closed when the Composable is removed from the tree
    DisposableEffect(Unit) {
        onDispose {
            client.close()
        }
    }

    var users by remember { mutableStateOf<List<User>?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        isLoading = true
        try {
            users = repository.getUsers()
        } catch (e: Exception) {
            error = e.message ?: "Unknown error"
        } finally {
            isLoading = false
        }
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .safeContentPadding()
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Users from Ktor",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(16.dp)
                )

                if (isLoading) {
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                error?.let {
                    Text("Error: $it", color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(16.dp))
                }

                users?.let { userList ->
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(userList) { user ->
                            Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                                Text(user.name, style = MaterialTheme.typography.titleLarge)
                                Text(user.email, style = MaterialTheme.typography.bodyMedium)
                                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
