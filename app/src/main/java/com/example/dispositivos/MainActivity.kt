package com.example.dispositivos

import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lvDispositivos = findViewById<ListView>(R.id.lvDispositivos)
        val gvLibros = findViewById<GridView>(R.id.gvLibros)

        val adaptadorDispositivos = DispositivoAdapter(this, Catalogo.dispositivos)
        lvDispositivos.adapter = adaptadorDispositivos

        lvDispositivos.setOnItemClickListener { _, _, position, _ ->
            val d = adaptadorDispositivos.getItem(position)
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra(DetalleActivity.EXTRA_NOMBRE, d.nombre)
                putExtra(DetalleActivity.EXTRA_DESCRIPCION, d.descripcion)
                putExtra(DetalleActivity.EXTRA_ICONO, d.icono)
            }
            startActivity(intent)
        }

        val listaLibros = listOf(
            Libro("Clean Code", "Robert C. Martin", R.drawable.ic_telefono),
            Libro("Kotlin in Action", "Dmitry Jemerov", R.drawable.ic_tablet),
            Libro("Android Programming", "Bill Phillips", R.drawable.ic_plegable),
            Libro("The Pragmatic Programmer", "Andrew Hunt", R.drawable.ic_reloj),
            Libro("Design Patterns", "Erich Gamma", R.drawable.ic_tv),
            Libro("Refactoring", "Martin Fowler", R.drawable.ic_chromebook)
        )
        gvLibros.adapter = LibroAdapter(this, listaLibros)
    }
}