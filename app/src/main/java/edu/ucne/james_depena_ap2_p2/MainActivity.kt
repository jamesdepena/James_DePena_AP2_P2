package edu.ucne.james_depena_ap2_p2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import edu.ucne.james_depena_ap2_p2.presentation.navigation.NavigationAppDisplay
import edu.ucne.james_depena_ap2_p2.ui.theme.James_DePena_AP2_P2Theme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            James_DePena_AP2_P2Theme {
                NavigationAppDisplay()
            }
        }
    }
}