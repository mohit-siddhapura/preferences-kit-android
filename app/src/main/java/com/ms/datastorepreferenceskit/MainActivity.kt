package com.ms.datastorepreferenceskit

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.ms.datastorepreferenceskit.presentation.main.MainContract
import com.ms.datastorepreferenceskit.presentation.main.MainViewModel
import com.ms.datastorepreferenceskit.ui.theme.DataStorePreferencesKitTheme
import dagger.hilt.android.AndroidEntryPoint

private const val SECRET_TOKEN = "Hello world!"

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DataStorePreferencesKitTheme {
                val state by viewModel.state.collectAsState()
                val context = LocalContext.current

                LaunchedEffect(Unit) {
                    viewModel.effect.collect { effect ->
                        when (effect) {
                            is MainContract.Effect.ShowError -> {
                                Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                MainScreen(
                    state = state,
                    onIntent = viewModel::handleIntent
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    state: MainContract.State,
    onIntent: (MainContract.Intent) -> Unit
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator()
            }

            Button(
                onClick = {
                    onIntent(MainContract.Intent.EncryptToken(SECRET_TOKEN))
                }
            ) {
                Text("Save Data (Encrypt)")
            }
            Button(
                onClick = {
                    onIntent(MainContract.Intent.DecryptToken)
                }
            ) {
                Text("Read Data (Decrypt)")
            }
            Button(
                onClick = {
                    onIntent(MainContract.Intent.Logout)
                }
            ) {
                Text("Logout (Keep Theme)")
            }
            
            Text(
                modifier = Modifier.padding(top = 16.dp),
                text = "Stored Preferences:\n${state.token}"
            )
        }
    }
}
