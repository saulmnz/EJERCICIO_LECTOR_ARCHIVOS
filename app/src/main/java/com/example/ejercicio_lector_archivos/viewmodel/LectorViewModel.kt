package com.example.ejercicio_lector_archivos.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.ejercicio_lector_archivos.model.EstadoCarga
import kotlin.random.Random

/**
 * VIEWMODEL PARA EL EJERCICIO 1: LECTOR DE ARCHIVOS ASÍNCRONO.
 * - USA CORRUTINAS PARA SIMULAR CARGA.
 * - USA STATEFLOW PARA NOTIFICAR PROGRESO AL PÚBLICO (UI).
 */
class LectorViewModel : ViewModel() {

    // 🔹 ESTADO INTERNO: SOLO EL VIEWMODEL PUEDE MODIFICARLO
    private val _estado = MutableStateFlow(EstadoCarga.INICIO)
    private val _progreso = MutableStateFlow(0)
    private val _resultado = MutableStateFlow("")

    // 🔹 ESTADO PÚBLICO: LA UI SOLO PUEDE LEERLO
    val estado: StateFlow<EstadoCarga> = _estado
    val progreso: StateFlow<Int> = _progreso
    val resultado: StateFlow<String> = _resultado

    /**
     * INICIA LA SIMULACIÓN DE CARGA (LLAMADO POR LA UI).
     */
    fun iniciarCarga() {
        // 🔹 REINICIA ESTADO
        _estado.value = EstadoCarga.INICIO
        _progreso.value = 0
        _resultado.value = ""

        // 🔹 LANZA CORRUTINA SEGURA (SE CANCELA SI SALES DE LA PANTALLA)
        viewModelScope.launch {
            // 🔹 GENERA TAMAÑO ALEATORIO (1 A 10 MB)
            val tamanoMB = Random.nextInt(1, 11)
            // 🔹 REGLA: MÁS GRANDE → MÁS LENTO (200ms POR MB)
            val delayPorBloque = 200L * tamanoMB

            // 🔹 CAMBIA A ESTADO "CARGANDO"
            _estado.value = EstadoCarga.CARGANDO

            // 🔹 SIMULA CARGA EN 10 BLOQUES (10%, 20%, ..., 100%)
            for (porcentaje in 10..100 step 10) {
                // 🔹 PAUSA SIN BLOQUEAR (RESPONDE A LA PREGUNTA: ¿QUÉ PASA SIN delay? → NO HABRÍA PAUSAS → SALTO DIRECTO A 100%)
                delay(delayPorBloque)

                // 🔹 ACTUALIZA PROGRESO → NOTIFICA A LA UI AUTOMÁTICAMENTE (RESPONDE: StateFlow IMPLEMENTA OBSERVER)
                _progreso.value = porcentaje

                // 🔹 CEDE CONTROL (OPTIMIZACIÓN)
                yield()
            }

            // 🔹 FINALIZA
            _estado.value = EstadoCarga.FINALIZADO
            _resultado.value = "Archivo de $tamanoMB MB cargado"
        }
        // 🔹 RESPONDE: ¿POR QUÉ viewModelScope? → PARA QUE LA CORRUTINA SE CANCELE AUTOMÁTICAMENTE AL DESTRUIR EL VIEWMODEL (EVITA FUGAS Y CRASHES)
    }
}