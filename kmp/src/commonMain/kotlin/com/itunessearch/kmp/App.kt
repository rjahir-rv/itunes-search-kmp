package com.itunessearch.kmp

import androidx.compose.runtime.Composable
import com.itunessearch.kmp.navigation.NavManager
import com.itunessearch.kmp.ui.theme.ItunesSearchTheme

@Composable
fun App() {
    ItunesSearchTheme {
        NavManager()
    }
}



