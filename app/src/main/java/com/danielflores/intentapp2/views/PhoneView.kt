package com.danielflores.intentapp2.views

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
fun PhoneView(){
    var number by remember { mutableStateOf("") }
    var context = LocalContext.current
    var numberList = listOf<String>("1","2","3","4","5","6","7","8","9","*", "0", "#")

    Scaffold {
        Column(
            modifier = Modifier
                .padding(it),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(number, fontSize = 40.sp)
            Spacer(modifier = Modifier.height(50.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(3)
            ) {
                items(numberList){
                    CircleItem(
                        it
                    ) {
                        number += it
                    }
                }
            }
            Spacer(
                modifier = Modifier.height(20.dp)
            )
            Row {
                IconButton(
                    onClick = {
                        number.dropLast(1)
                    }
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.Backspace,
                        contentDescription = ""
                    )
                }
                Spacer(
                    modifier = Modifier.width(20.dp)
                )
                IconButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, "tel:$number".toUri())
                        context.startActivity(intent)
                    }
                ) {
                    Icon(
                        Icons.Default.Call,
                        ""
                    )
                }
            }
        }
    }
}

@Composable
fun CircleItem(
    number: String,
    onClick: () -> Unit
){
    Box(
        modifier = Modifier
            .size(100.dp)
            .padding(10.dp)
            .clip(CircleShape)
            .clickable{
                onClick()
            }
            .background(Color(0xFF338B0C)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = number)
    }
}