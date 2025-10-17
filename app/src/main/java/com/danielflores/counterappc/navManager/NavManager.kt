package com.danielflores.counterappc.navManager

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.danielflores.counterappc.viewmodels.CounterViewModel
import com.danielflores.counterappc.views.HomeView

/***
 * Project: CounterAppC
 * Package: com.danielflores.counterappc.navManager
 * Created by Kevin Daniel Flores Nataren
 * File created at 10/October/2025 at 14:40
 * All rights reserved 2025.
 **/

@Composable
fun NavManager(counterViewModel: CounterViewModel){
    val controller = rememberNavController()
    NavHost(
        navController = controller,
        startDestination = "Home"
    ){
        composable("Home") {
            HomeView(counterViewModel)
        }
    }
}