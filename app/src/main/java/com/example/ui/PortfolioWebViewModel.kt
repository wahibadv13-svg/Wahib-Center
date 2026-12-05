package com.example.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PortfolioSiteConfig {
    const val PORTFOLIO_URL = "https://alucarderor-cpu.github.io/Wahib-computer-profile-2026/"
    const val PORTFOLIO_DOMAIN_HOST = "alucarderor-cpu.github.io"
    const val PORTFOLIO_TITLE_DEFAULT = "Wahib Profile"
}

data class PortfolioWebUiState(
    val currentUrl: String = PortfolioSiteConfig.PORTFOLIO_URL,
    val pageTitle: String = PortfolioSiteConfig.PORTFOLIO_TITLE_DEFAULT,
    val progress: Int = 0,
    val isLoading: Boolean = true,
    val canGoBack: Boolean = false,
    val errorMessage: String? = null,
)

class PortfolioWebViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PortfolioWebUiState())
    val uiState: StateFlow<PortfolioWebUiState> = _uiState.asStateFlow()

    fun onPageStarted(url: String?) {
        _uiState.update { current ->
            current.copy(
                currentUrl = url?.takeIf { it.isNotBlank() } ?: current.currentUrl,
                isLoading = true,
                errorMessage = null,
            )
        }
    }

    fun onProgressChanged(newProgress: Int) {
        _uiState.update { current ->
            current.copy(
                progress = newProgress.coerceIn(0, 100),
                isLoading = newProgress < 100,
            )
        }
    }

    fun onPageFinished(url: String?, canGoBack: Boolean) {
        _uiState.update { current ->
            current.copy(
                currentUrl = url?.takeIf { it.isNotBlank() } ?: current.currentUrl,
                isLoading = false,
                progress = 100,
                canGoBack = canGoBack,
            )
        }
    }

    fun onTitleReceived(title: String?) {
        val cleaned = title?.trim().orEmpty()
        if (cleaned.isNotEmpty() && !cleaned.startsWith("http", ignoreCase = true)) {
            _uiState.update { it.copy(pageTitle = cleaned) }
        }
    }

    fun onMainFrameError(description: String?) {
        _uiState.update {
            it.copy(
                isLoading = false,
                errorMessage = description?.takeIf { msg -> msg.isNotBlank() }
                    ?: "Network connection unavailable.",
            )
        }
    }

    fun clearErrorForRetry() {
        _uiState.update {
            it.copy(
                isLoading = true,
                progress = 10,
                errorMessage = null,
            )
        }
    }
}
