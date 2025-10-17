package com.danielflores.counterappc.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.danielflores.counterappc.viewmodels.CounterViewModel

/***
 * Project: CounterAppC
 * Package: com.danielflores.counterappc.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 10/October/2025 at 14:42
 * All rights reserved 2025.
 **/

@Composable
fun HomeView(counterViewModel: CounterViewModel){
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Content(innerPadding, counterViewModel)
    }
}

@Composable
fun Content(paddingValues: PaddingValues, counterViewModel: CounterViewModel){
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    ) {
        Text("Counter: ${counterViewModel.counter.value}")
        Spacer(modifier = Modifier.height(15.dp))
        Button(
            onClick = {
                counterViewModel.increment()
            }
        ) {
            Text("Increment")
        }
        Spacer(modifier = Modifier.height(15.dp))
        Button(
            onClick = {
                counterViewModel.decrement()
            }
        ) {
            Text("Decrement")
        }
    }
}