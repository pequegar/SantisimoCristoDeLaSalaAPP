package com.ignacio.santisimocristodelasala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ignacio.santisimocristodelasala.model.incidenciasEjemplo
import com.ignacio.santisimocristodelasala.ui.scenes.AppIncidencias
import com.ignacio.santisimocristodelasala.ui.scenes.Bienvenida
import com.ignacio.santisimocristodelasala.ui.scenes.pantallaLista
import com.ignacio.santisimocristodelasala.ui.theme.SantisimoCristoDeLaSalaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SantisimoCristoDeLaSalaTheme() {
                AppIncidencias()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

}