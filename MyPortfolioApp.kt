package com.personal.myportfolio.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.personal.myportfolio.settings.AppPalette
import com.personal.myportfolio.settings.AppearanceMode
import com.personal.myportfolio.settings.AppearanceSettings
import com.personal.myportfolio.ui.screens.AccountsScreen
import com.personal.myportfolio.ui.screens.DashboardScreen
import com.personal.myportfolio.ui.screens.ReportsScreen
import com.personal.myportfolio.ui.screens.SettingsScreen
import com.personal.myportfolio.ui.screens.TransactionsScreen
import com.personal.myportfolio.ui.screens.SmsImportScreen
import com.personal.myportfolio.ui.screens.FinanceAccountsScreen
import com.personal.myportfolio.ui.screens.FinanceTransactionsScreen
import com.personal.myportfolio.ui.screens.FinanceDashboardScreen

private data class AppDestination(
    val route: String,
    val title: String,
    val symbol: String
)

private val destinations = listOf(
    AppDestination("dashboard", "خانه", "●"),
    AppDestination("transactions", "تراکنش‌ها", "↕"),
    AppDestination("accounts", "حساب‌ها", "▣"),
    AppDestination("reports", "گزارش", "◫"),
    AppDestination("settings", "تنظیمات", "⚙"),
    AppDestination("sms-import", "پیامک", "✉")
)

@Composable
fun MyPortfolioApp(
    settings: AppearanceSettings,
    onAppearanceModeChange: (AppearanceMode) -> Unit,
    onPaletteChange: (AppPalette) -> Unit
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                destinations.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(
                                    navController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Text(text = destination.symbol)
                        },
                        label = {
                            Text(
                                text = destination.title,
                                maxLines = 1
                            )
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("dashboard") {
                FinanceDashboardScreen()
            }

            composable("transactions") {
                FinanceTransactionsScreen()
            }

            composable("accounts") {
                FinanceAccountsScreen()
            }

            composable("reports") {
                ReportsScreen()
            }

            composable("sms-import") { SmsImportScreen() }

            composable("settings") {
                SettingsScreen(
                    settings = settings,
                    onAppearanceModeChange = onAppearanceModeChange,
                    onPaletteChange = onPaletteChange
                )
            }
        }
    }
}
