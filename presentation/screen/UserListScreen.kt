package com.cipher.again.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cipher.again.presentation.viewmodel.UserViewModel

@Composable
fun UserListScreen(viewModel: UserViewModel = hiltViewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when{
        uiState.isLoading && uiState.users.isEmpty() -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                CircularProgressIndicator()
            }
        }
        uiState.error != null && uiState.users.isEmpty() ->{
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                Text(
                    text = uiState.error ?: "Unknown Error"
                )
            }
        }
        uiState.users.isEmpty() -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No Users Found")
            }
        }
        else -> {

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {

                items(uiState.users) { user ->

                    UserItem(
                        name = user.name,
                        email = user.email,
                        companyName = user.companyName
                    )
                }
            }
        }
    }
}

@Composable
fun UserItem(
    name: String,
    email: String,
    companyName: String
) {

    androidx.compose.foundation.layout.Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Text(
            text = name,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = email
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = companyName
        )
    }

    HorizontalDivider()
}