package com.itunessearch.kmp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.itunessearch.kmp.screens.DetailScreen
import com.itunessearch.kmp.screens.HomeScreen
import com.itunessearch.kmp.screens.ResultScreen

@Composable
fun NavManager(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Home){
        composable<Home> {
            HomeScreen(navController)
        }

        composable<Result> { item ->
            val result = item.toRoute<Result>()
            ResultScreen(navController, result.search)
        }

        composable<Detail> { item ->
            val detail = item.toRoute<Detail>()
            DetailScreen(navController, detail)
        }

    }

}