package com.example.findmypet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.findmypet.ui.theme.FindMyPetTheme
import com.example.findmypet.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //WindowCompat.setDecorFitsSystemWindows(window, true)
        //enableEdgeToEdge()
        setContent {
            FindMyPetTheme {
                Scaffold() { paddingValues ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize().fillMaxHeight()
                            .padding(paddingValues)
                            //.padding(WindowInsets.statusBars.asPaddingValues())
                    ) {
                        AppNavigation()
                    }
                }
            }
        }
    }
}