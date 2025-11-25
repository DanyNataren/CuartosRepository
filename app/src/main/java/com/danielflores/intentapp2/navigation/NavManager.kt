package com.danielflores.intentapp2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.danielflores.intentapp2.views.EmailContent
import com.danielflores.intentapp2.views.PhoneView
import com.danielflores.intentapp2.views.SmsView

/***
 * Project: IntentApp2
 * Package: com.danielflores.intentapp2.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 11/November/2025 at 14:19
 * All rights reserved 2025.
 **/

@Composable
fun NavManager(navController: NavHostController){
    NavHost(
        navController,
        startDestination = Routes.SmsView.route
    ){
        composable(
            Routes.PhoneView.route
        ) {
            PhoneView()
        }

        composable(
            Routes.SmsView.route
        ) {
            SmsView()
        }

        composable(
            Routes.EmailView.route
        ) {
            EmailContent()
        }
    }
}