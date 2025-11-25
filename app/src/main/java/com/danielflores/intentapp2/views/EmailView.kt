package com.danielflores.intentapp2.views

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri

/***
 * Project: IntentApp2
 * Package: com.danielflores.intentapp2.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 11/November/2025 at 13:54
 * All rights reserved 2025.
 **/


@Composable
fun EmailContent(){
    Column {
        var email by remember { mutableStateOf("") }
        var subject by remember { mutableStateOf("") }
        var message by remember { mutableStateOf("") }
        val context = LocalContext.current
        Text("Email View")

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label={ Text("Email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        )

        OutlinedTextField(
            value = subject,
            onValueChange = { subject = it },
            label={ Text("Subject") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        )

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label={ Text("Message") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .padding(20.dp)
        )

        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_SEND)
                val emailAddress = arrayOf(email)
                intent.putExtra(Intent.EXTRA_EMAIL, emailAddress)
                intent.putExtra(Intent.EXTRA_SUBJECT, subject)
                intent.putExtra(Intent.EXTRA_TEXT, message)
                intent.type = "message/rfc822"
                context.startActivity(Intent.createChooser(intent, "Email client"))
            }
        ) {
            Text("Send")
        }
    }
}