package com.example.dispositivos

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val nombre = intent.getStringExtra(EXTRA_NOMBRE).orEmpty()
        val descripcion = intent.getStringExtra(EXTRA_DESCRIPCION).orEmpty()
        val icono = intent.getIntExtra(EXTRA_ICONO, 0)

        findViewById<TextView>(R.id.tvNombre)?.text = nombre
        findViewById<TextView>(R.id.tvDetalle)?.text = descripcion
        if (icono != 0) {
            findViewById<ImageView>(R.id.ivIcono)?.setImageResource(icono)
        }

        findViewById<Button>(R.id.btnVolver)?.setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_NOMBRE = "extra_nombre"
        const val EXTRA_DESCRIPCION = "extra_descripcion"
        const val EXTRA_ICONO = "extra_icono"
    }
}