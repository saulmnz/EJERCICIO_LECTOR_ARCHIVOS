package com.example.ejercicio_lector_archivos.model

/**
 * ESTADOS DEL PROCESO DE CARGA (PARA EL EJERCICIO 1).
 * ES UN MODELO PURO: SOLO DATOS, SIN LÓGICA.
 */

enum class EstadoCarga {
    INICIO,       // ← ANTES DE INICIAR
    CARGANDO,     // ← DURANTE LA SIMULACIÓN
    FINALIZADO    // ← AL TERMINAR
}