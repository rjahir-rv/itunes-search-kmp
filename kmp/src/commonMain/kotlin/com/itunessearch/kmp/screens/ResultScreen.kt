package com.itunessearch.kmp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.itunessearch.kmp.components.ImageItem
import com.itunessearch.kmp.viewmodel.MainViewModel
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import itunessearch.kmp.generated.resources.Res
import itunessearch.kmp.generated.resources.ic_arrow_back
import com.itunessearch.kmp.navigation.Detail

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(navController: NavController, search: String){
    val viewModel= koinViewModel<MainViewModel>()
    val filteredList by viewModel.filteredList.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    LaunchedEffect(Unit){
        viewModel.getSearch(search)
    }

    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text(text = "${filteredList.size} Results") },
                navigationIcon = {
                    IconButton( onClick = {navController.popBackStack()}
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_arrow_back),
                            contentDescription = "icon back"
                        )
                    }

                }
            )
        }
    ) {

        paddingValues ->
        Surface(modifier = Modifier.padding(paddingValues)) {
            Box(modifier = Modifier.fillMaxSize()) {
                Column {
                    TextField(
                        value = searchQuery,
                        onValueChange = viewModel::onSearch,
                        label = { Text("Buscar por nombre") },
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        shape = RoundedCornerShape(24.dp)
                    )
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(102.dp),
                        contentPadding = PaddingValues(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ){
                        items(filteredList){ item ->
                            ImageItem(
                                image = item.artWorkUrl100,
                                name = item.trackName
                            ){
                                navController.navigate(Detail(
                                    trackName = item.trackName,
                                    artWorkUrl100 = item.artWorkUrl100,
                                    longDescription = item.longDescription,
                                    kind = item.kind
                                ))
                            }
                        }
                    }
                }
                if (isLoading) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.White.copy(alpha = 0.7f)),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }

        }
    }

}