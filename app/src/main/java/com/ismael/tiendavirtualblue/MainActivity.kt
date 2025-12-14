package com.ismael.tiendavirtualblue

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.ismael.tiendavirtualblue.ui.navigation.AppBottomBar
import com.ismael.tiendavirtualblue.ui.navigation.AppNavGraph
import com.ismael.tiendavirtualblue.ui.theme.TiendaVirtualBlueTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TiendaVirtualBlueTheme {

                val navController = rememberNavController()

                Scaffold(
                    bottomBar = { AppBottomBar(navController) }
                ) { paddingValues ->
                    AppNavGraph(
                        navController = navController,
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}
