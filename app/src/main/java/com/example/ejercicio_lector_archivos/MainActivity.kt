package com.example.ejercicio_lector_archivos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ejercicio_lector_archivos.ui.theme.PantallaLector
import com.example.ejercicio_lector_archivos.viewmodel.LectorViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {

                    // 🔹 DESCOMENTA UNO DE LOS DOS:

                    // PARA EL EJERCICIO 1 (LECTOR):
                    val vm: LectorViewModel = viewModel()
                    PantallaLector(vm)

                }
            }
        }
    }
}