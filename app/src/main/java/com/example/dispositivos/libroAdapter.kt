package com.example.dispositivos

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.DrawableRes

data class Libro(
    val titulo: String,
    val autor: String,
    @DrawableRes val portada: Int
)

class LibroAdapter(
    private val context: Context,
    private val libros: List<Libro>
) : BaseAdapter() {

    private class ViewHolder(v: View) {
        val ivPortada: ImageView = v.findViewById(R.id.ivPortada)
        val tvTitulo: TextView = v.findViewById(R.id.tvTitulo)
        val tvAutor: TextView = v.findViewById(R.id.tvAutor)
    }

    override fun getCount(): Int = libros.size
    override fun getItem(position: Int): Libro = libros[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val celda = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_libro, parent, false)
            .also { it.tag = ViewHolder(it) }

        val h = celda.tag as ViewHolder
        val libro = libros[position]
        h.ivPortada.setImageResource(libro.portada)
        h.tvTitulo.text = libro.titulo
        h.tvAutor.text = libro.autor
        return celda
    }
}