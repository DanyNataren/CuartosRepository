package com.danielflores.counterappc.viewmodels

import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel

/***
 * Project: CounterAppC
 * Package: com.danielflores.counterappc.viewmodels
 * Created by Kevin Daniel Flores Nataren
 * File created at 10/October/2025 at 14:13
 * All rights reserved 2025.
 **/
class CounterViewModel: ViewModel() {
    private val _counter: MutableState<Int> = mutableIntStateOf(0)
    val counter: MutableState<Int> = _counter

    fun increment(){
        _counter.value++
    }

    fun decrement(){
        if (_counter.value <= 0){
            return
        }
        _counter.value--
    }
}