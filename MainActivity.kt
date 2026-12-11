package com.personal.myportfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.personal.myportfolio.settings.SettingsViewModel
import com.personal.myportfolio.ui.MyPortfolioApp
import com.personal.myportfolio.ui.theme.MyPortfolioTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            val settingsViewModel: SettingsViewModel = viewModel()
            val settings by settingsViewModel.settings.collectAsState()

            MyPortfolioTheme(settings = settings) {
                MyPortfolioApp(
                    settings = settings,
                    onAppearanceModeChange = settingsViewModel::setAppearanceMode,
                    onPaletteChange = settingsViewModel::setPalette
                )
            }
        }
    }
}
