package com.ignacio.santisimocristodelasala.ui.components

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ignacio.santisimocristodelasala.model.Incidencia
import com.ignacio.santisimocristodelasala.model.Prioridad

@Composable
fun IncidenciaCard(incidencia: Incidencia, onCLick:()-> Unit, modifier: Modifier = Modifier) {

    Card(
        modifier.fillMaxWidth()
            .clickable{onCLick()}
    ) {
        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                if(incidencia.cerrada){
                    Icons.Default.CheckCircle
                }else{
                    Icons.Default.Warning
                },
                contentDescription =
                    if(incidencia.cerrada){
                        "Cerrada"
                    }else{
                        "NO ha sido cerrada perro"
                    }
            )

            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(incidencia.titulo, style = MaterialTheme.typography.titleMedium)
                Text(incidencia.aula, style = MaterialTheme.typography.bodyMedium)
            }
            Box(Modifier.background(colorDe(incidencia.prioridad))) {
                Text(incidencia.prioridad.etiqueta, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
fun colorDe(prioridad: Prioridad): Color = when(prioridad){
    Prioridad.ALTA -> MaterialTheme.colorScheme.errorContainer
    Prioridad.MEDIA -> MaterialTheme.colorScheme.tertiaryContainer
    Prioridad.BAJA -> MaterialTheme.colorScheme.secondaryContainer
}