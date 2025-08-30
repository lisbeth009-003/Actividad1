package com.example.appactividad1.entities

data class Transaccion(
    val fecha: String,
    val tipo: String,
    val observacion: String,
    val monto: Double,
    val esIngreso: Boolean
)