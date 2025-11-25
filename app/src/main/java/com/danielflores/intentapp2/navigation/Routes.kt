package com.danielflores.intentapp2.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Sms
import androidx.compose.ui.graphics.vector.ImageVector

/***
 * Project: IntentApp2
 * Package: com.danielflores.intentapp2.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 11/November/2025 at 14:22
 * All rights reserved 2025.
 **/


sealed class Routes(
    val icon: ImageVector,
    val title: String,
    val route: String
) {
    data object PhoneView: Routes(
        icon = Icons.Default.Phone,
        title = "Phone",
        route = "PhoneView"
    )

    data object SmsView: Routes(
        icon = Icons.Default.Sms,
        title = "Sms",
        route = "SmsView"
    )

    data object EmailView: Routes(
        icon = Icons.Default.Email,
        title = "Email",
        route = "EmailView"
    )
}