package com.ejemplo.descuentosapp.model

data class Descuento(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val categoria: String,
    val emoji: String,
    val porcentaje: Int,
    val precioOriginalNumero: Int,
    val tiempoRestante: String
) {
    val ahorroNumero: Int
        get() = (precioOriginalNumero * porcentaje) / 100

    val precioFinalNumero: Int
        get() = precioOriginalNumero - ahorroNumero

    val precioOriginal: String
        get() = "$${precioOriginalNumero}"

    val ahorro: String
        get() = "-$${ahorroNumero}"

    val precioConDescuento: String
        get() = "$${precioFinalNumero}"
}