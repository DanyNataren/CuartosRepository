package com.danielflores.cuartoa2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.danielflores.cuartoa2.presentation.NavManager.NavManager
import com.danielflores.cuartoa2.presentation.components.CustomFloatingActionButton
import com.danielflores.cuartoa2.presentation.components.CustomIconButton
import com.danielflores.cuartoa2.presentation.components.CustomOutlinedButton
import com.danielflores.cuartoa2.presentation.components.NormalButton
import com.danielflores.cuartoa2.presentation.views.DetailsView
import com.danielflores.cuartoa2.presentation.views.HomeView
import com.danielflores.cuartoa2.ui.theme.CuartoA2Theme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            Text("Hola mundo desde Suchiapa york")
            CuartoA2Theme {
                NavManager()
            }
        }
    }
}

