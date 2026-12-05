package com.example

import com.example.ui.PortfolioSiteConfig
import com.example.ui.PortfolioWebViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PortfolioWebViewModelTest {

    @Test
    fun `initial state points to Wahib computer profile 2026 url`() {
        val vm = PortfolioWebViewModel()
        val state = vm.uiState.value
        assertEquals(
            "https://alucarderor-cpu.github.io/Wahib-computer-profile-2026/",
            state.currentUrl,
        )
        assertTrue(state.isLoading)
    }

    @Test
    fun `progress and page finished update loading and back state`() {
        val vm = PortfolioWebViewModel()
        vm.onProgressChanged(60)
        assertEquals(60, vm.uiState.value.progress)
        assertTrue(vm.uiState.value.isLoading)

        vm.onPageFinished(
            url = "https://alucarderor-cpu.github.io/Wahib-computer-profile-2026/#projects",
            canGoBack = true,
        )
        assertFalse(vm.uiState.value.isLoading)
        assertEquals(100, vm.uiState.value.progress)
        assertTrue(vm.uiState.value.canGoBack)
    }

    @Test
    fun `title ignores raw urls and accepts page titles`() {
        val vm = PortfolioWebViewModel()
        vm.onTitleReceived("https://example.com")
        assertEquals(PortfolioSiteConfig.PORTFOLIO_TITLE_DEFAULT, vm.uiState.value.pageTitle)

        vm.onTitleReceived("Wahib — Computer Architecture")
        assertEquals("Wahib — Computer Architecture", vm.uiState.value.pageTitle)
    }

    @Test
    fun `main frame error sets message and retry clears it`() {
        val vm = PortfolioWebViewModel()
        vm.onMainFrameError("ERR_INTERNET_DISCONNECTED")
        assertEquals("ERR_INTERNET_DISCONNECTED", vm.uiState.value.errorMessage)
        assertFalse(vm.uiState.value.isLoading)

        vm.clearErrorForRetry()
        assertNull(vm.uiState.value.errorMessage)
        assertTrue(vm.uiState.value.isLoading)
    }
}
