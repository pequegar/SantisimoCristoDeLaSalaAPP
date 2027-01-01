package com.ignacio.santisimocristodelasala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ignacio.santisimocristodelasala.ui.scenes.AppAlumnos
import com.ignacio.santisimocristodelasala.ui.theme.SantisimoCristoDeLaSalaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SantisimoCristoDeLaSalaTheme() {
                AppAlumnos()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

}