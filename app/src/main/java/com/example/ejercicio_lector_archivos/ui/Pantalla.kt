package com.example.ejercicio_lector_archivos.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ejercicio_lector_archivos.model.EstadoCarga
import com.example.ejercicio_lector_archivos.viewmodel.LectorViewModel

@Composable
fun PantallaLector(viewModel: LectorViewModel) {
    // 🔹 OBSERVAR ESTADOS (CADA CAMBIO → RECOMPOSICIÓN)
    val estadoActual by viewModel.estado.collectAsState()
    val progresoActual by viewModel.progreso.collectAsState()
    val resultadoActual by viewModel.resultado.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Estado: $estadoActual", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        // 🔹 BARRA DE PROGRESO (0.0f A 1.0f)
        LinearProgressIndicator(
            progress = { progresoActual / 100f },
            modifier = Modifier.fillMaxWidth().height(8.dp)
        )
        Text("$progresoActual%", style = MaterialTheme.typography.titleMedium)

        Spacer(Modifier.height(16.dp))
        if (estadoActual == EstadoCarga.FINALIZADO) {
            Text(resultadoActual, color = MaterialTheme.colorScheme.primary)
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = { viewModel.iniciarCarga() },
            enabled = estadoActual != EstadoCarga.CARGANDO
        ) {
            Text("Iniciar Carga")
        }
    }
}