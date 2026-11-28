package com.example.dispositivos

import androidx.annotation.DrawableRes

data class Dispositivo(
    val nombre: String,
    val descripcion: String,
    @DrawableRes val icono: Int
)

object Catalogo {
    val dispositivos = listOf(
        Dispositivo("Teléfono", "El formato principal de Android", R.drawable.ic_telefono),
        Dispositivo("Tablet", "Pantalla grande, ancho mínimo de 600 dp", R.drawable.ic_tablet),
        Dispositivo("Plegable", "Una pantalla que cambia de tamaño al abrirse", R.drawable.ic_plegable),
        Dispositivo("Reloj con Wear OS", "Interacciones breves en la muñeca", R.drawable.ic_reloj),
        Dispositivo("Televisor con Android TV", "Contenido a distancia, con control remoto", R.drawable.ic_tv),
        Dispositivo("Automóvil (Android for Cars)", "Pantalla del vehículo, mínima distracción", R.drawable.ic_auto),
        Dispositivo("Chromebook (ChromeOS)", "Apps Android en una laptop con teclado", R.drawable.ic_chromebook),
        Dispositivo("Visor de Android XR", "Realidad extendida: apps en el espacio", R.drawable.ic_xr)
    )
}
