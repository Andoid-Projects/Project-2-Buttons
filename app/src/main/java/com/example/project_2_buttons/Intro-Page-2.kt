package com.example.project_2_buttons

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun page2() {
    Column {
        Text(
            text = "He is a published Play Store developer and an active open-source contributor...",
            modifier= Modifier.fillMaxWidth()
        )
    }

}
