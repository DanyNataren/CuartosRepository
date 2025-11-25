package com.danielflores.intentapp2.views

import android.annotation.SuppressLint
import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.danielflores.intentapp2.navigation.NavManager
import com.danielflores.intentapp2.navigation.Routes

/***
 * Project: IntentApp2
 * Package: com.danielflores.intentapp2.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 11/November/2025 at 14:31
 * All rights reserved 2025.
 **/


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeView(){
    val navController = rememberNavController()
    val navigationRoutes = listOf(
        Routes.PhoneView,
        Routes.SmsView,
        Routes.EmailView
    )
    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        bottomBar = {
            BottomNav(navController, navigationRoutes)
        }
    ) {
        NavManager(navController)
    }

}


@Composable
fun BottomNav(navController: NavHostController, routes: List<Routes>){
    BottomAppBar {
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            val currentRoute = currentRoute(navController)
            routes.forEach {
                NavigationBarItem(
                    icon = {
                        Icon(
                            it.icon,
                            contentDescription = "",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    },
                    label = { Text(it.title) },
                    selected = currentRoute == it.route,
                    onClick = {
                        navController.navigate(it.route)
                    },
                    alwaysShowLabel = false
                )
            }
        }
    }
}

@Composable
fun currentRoute(navHostController: NavHostController): String? {
    val currentRoute by navHostController.currentBackStackEntryAsState()
    return currentRoute?.destination?.route
}