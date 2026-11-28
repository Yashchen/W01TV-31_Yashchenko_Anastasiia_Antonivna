package ua.kpi.powerquality.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

/** Головний маршрутизатор навчального застосунку. */
@Composable
fun PowerQualityApp() {
    var destination by rememberSaveable { mutableStateOf("welcome") }

    when (destination) {
        "welcome" -> WelcomeScreen(onContinue = { destination = "auth" })
        "auth" -> AuthScreen(onAuthenticated = { destination = "dashboard" })
        else -> DashboardScreen(onSignOut = { destination = "auth" })
    }
}
