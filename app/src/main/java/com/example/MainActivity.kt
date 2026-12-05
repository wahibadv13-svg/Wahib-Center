package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.PortfolioWebViewModel
import com.example.ui.screens.PortfolioWebScreen
import com.example.ui.theme.WahibPortfolioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WahibPortfolioTheme {
                WahibPortfolioApp()
            }
        }
    }
}

@Composable
fun WahibPortfolioApp(
    viewModel: PortfolioWebViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PortfolioWebScreen(
        uiState = uiState,
        onPageStarted = viewModel::onPageStarted,
        onProgressChanged = viewModel::onProgressChanged,
        onPageFinished = viewModel::onPageFinished,
        onTitleReceived = viewModel::onTitleReceived,
        onMainFrameError = viewModel::onMainFrameError,
        onRetry = viewModel::clearErrorForRetry,
    )
}
