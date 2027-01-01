package com.ignacio.santisimocristodelasala.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ignacio.santisimocristodelasala.model.Alumno

@Composable
fun IncidenciaCard(alumno: Alumno, onCLick:()-> Unit, modifier: Modifier = Modifier) {

    Card(
        modifier.fillMaxWidth()
            .clickable{onCLick()}
    ) {
        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(alumno.nombre, style = MaterialTheme.typography.titleMedium)
                Text("$alumno.nota1", style = MaterialTheme.typography.bodyMedium)
            }

        }
    }
}