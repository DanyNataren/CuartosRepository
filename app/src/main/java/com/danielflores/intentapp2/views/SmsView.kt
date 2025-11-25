package com.danielflores.intentapp2.views

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri

/***
 * Project: IntentApp2
 * Package: com.danielflores.intentapp2.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 11/November/2025 at 13:54
 * All rights reserved 2025.
 **/


@Composable
fun SmsView(){
    Column(

    ) {
        var number by remember { mutableStateOf("") }
        var message by remember { mutableStateOf("") }
        val context = LocalContext.current
        Text("SmsView", fontSize = 40.sp, fontWeight = FontWeight.Bold)

        OutlinedTextField(
            value = number,
            onValueChange = { number = it },
            label={ Text("Number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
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

        IconButton(
            onClick = {
                val intent = Intent(Intent.ACTION_SENDTO)
                intent.data = "smsto:$number".toUri()
                intent.putExtra("sms_body", message)
                context.startActivity(intent)
            }
        ) {
            Icon(
                Icons.Default.Sms,
                ""
            )
        }
    }
}