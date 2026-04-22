package com.itunessearch.kmp.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.itunessearch.kmp.components.SearchComponent
import com.itunessearch.kmp.navigation.Result

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "ItunesSearch", fontWeight = FontWeight.Bold)
                }
            )
        }
    ) { paddingValues ->
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues)
        ) {
            ContentHome(navController = navController)
        }
    }
}


@Composable
fun ContentHome(navController: NavController) {
    var query by remember { mutableStateOf("") }

    SearchComponent(
        query = query,
        onQueryChange = { query = it },
        onSearch = {
            if (query.isNotEmpty()) {
                navController.navigate(Result(query))
            }
        }
    )
}
