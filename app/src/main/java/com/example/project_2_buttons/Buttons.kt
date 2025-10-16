package com.example.project_2_buttons

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun Intro_Button(navController: NavController) {
    Column {
        Text(
            text = "Chinmay Patil",
            modifier = Modifier.fillMaxWidth(),
            color = Color.Red,
            fontSize = 50.sp,
            textAlign = TextAlign.Center,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp,
            textDecoration = TextDecoration.Underline,
            lineHeight = 100.sp,
            overflow = TextOverflow.Ellipsis,
            maxLines = 2,
        )

        Text(
            text = "Chinmay Yashwant Patil is a passionate and ambitious B.Tech student...",
            modifier = Modifier.fillMaxWidth(),
            color = Color.DarkGray,
            fontFamily = FontFamily.Monospace
        )

        Button(onClick = { navController.navigate("page2") }) {
            Text("Filled Button")
        }
        FilledTonalButton(onClick = { navController.navigate("page2") }) {
            Text("Filled Tonal Button")
        }
        OutlinedButton(onClick = { navController.navigate("page2") }) {
            Text("Outlined Button")
        }
        ElevatedButton(onClick = { navController.navigate("page2") }) {
            Text("Elevated Button")
        }
        TextButton(onClick = { navController.navigate("page2") }) {
            Text("Text Button")
        }
    }
}
