package com.ejemplo.descuentosapp.data

import com.ejemplo.descuentosapp.model.Descuento

object RepositorioDescuentos {

    val descuentos = listOf(

        Descuento(
            id = 1,
            nombre = "Laptop Ultrabook Pro",
            descripcion = "Procesador i7, 16GB RAM, 512GB SSD.",
            categoria = "Tecnología",
            emoji = "💻",
            porcentaje = 25,
            precioOriginalNumero = 4500,
            tiempoRestante = "2 días"
        ),

        Descuento(
            id = 2,
            nombre = "Smart TV 55\"",
            descripcion = "4K UHD, HDR, Smart Apps.",
            categoria = "Hogar",
            emoji = "📺",
            porcentaje = 30,
            precioOriginalNumero = 3200,
            tiempoRestante = "5 días"
        ),

        Descuento(
            id = 3,
            nombre = "Audífonos Pro",
            descripcion = "Noise Cancelling inalámbricos.",
            categoria = "Audio",
            emoji = "🎧",
            porcentaje = 15,
            precioOriginalNumero = 800,
            tiempoRestante = ""
        )
    )
}