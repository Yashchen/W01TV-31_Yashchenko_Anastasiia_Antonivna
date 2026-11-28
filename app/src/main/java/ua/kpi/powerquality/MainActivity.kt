package ua.kpi.powerquality

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ua.kpi.powerquality.ui.PowerQualityApp
import ua.kpi.powerquality.ui.theme.PowerQualityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PowerQualityTheme {
                PowerQualityApp()
            }
        }
    }
}
