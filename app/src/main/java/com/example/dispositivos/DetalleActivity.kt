package com.example.dispositivos

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE = "extra_nombre"
        const val EXTRA_DESCRIPCION = "extra_descripcion"
        const val EXTRA_ICONO = "extra_icono"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val nombre = intent.getStringExtra(EXTRA_NOMBRE) ?: ""
        val descripcion = intent.getStringExtra(EXTRA_DESCRIPCION) ?: ""
        val icono = intent.getIntExtra(EXTRA_ICONO, 0)

        findViewById<ImageView>(R.id.ivDetalleIcono).setImageResource(icono)
        findViewById<TextView>(R.id.tvDetalleNombre).text = nombre
        findViewById<TextView>(R.id.tvDetalleDescripcion).text = descripcion

        findViewById<Button>(R.id.btnVolver).setOnClickListener {
            finish()
        }
    }
}¡