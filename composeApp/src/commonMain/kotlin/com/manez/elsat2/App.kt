package com.manez.elsat2

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.manez.elsat2.ui.navigation.AppNavigation


@Composable
fun App() {
    MaterialTheme {
        AppNavigation()
    }
}