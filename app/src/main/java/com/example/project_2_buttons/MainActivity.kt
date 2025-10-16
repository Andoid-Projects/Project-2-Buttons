package com.example.project_2_buttons

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.project_2_buttons.ui.theme.Project2ButtonsTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Project2ButtonsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
