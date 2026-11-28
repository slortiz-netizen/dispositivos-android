package com.example.dispositivos

import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val libros = listOf(
            Libro("Cien años de soledad", "Gabriel García Márquez", android.R.drawable.ic_menu_gallery),
            Libro("El principito", "Antoine de Saint-Exupéry", android.R.drawable.ic_menu_gallery),
            Libro("1984", "George Orwell", android.R.drawable.ic_menu_gallery),
            Libro("Rayuela", "Julio Cortázar", android.R.drawable.ic_menu_gallery),
            Libro("Fahrenheit 451", "Ray Bradbury", android.R.drawable.ic_menu_gallery),
            Libro("Don Quijote", "Miguel de Cervantes", android.R.drawable.ic_menu_gallery)
        )

        val gvLibros = findViewById<GridView>(R.id.gvLibros)
        gvLibros.adapter = libroAdapter(this, libros)

        gvLibros.setOnItemClickListener { _, _, position, _ ->
            val libro = libros[position]
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra(DetalleActivity.EXTRA_NOMBRE, libro.titulo)
                putExtra(DetalleActivity.EXTRA_DESCRIPCION, libro.autor)
                putExtra(DetalleActivity.EXTRA_ICONO, libro.portada)
            }
            startActivity(intent)
        }
    }
}