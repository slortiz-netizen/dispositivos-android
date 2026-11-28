package com.example.dispositivos

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class pendientesActivity : AppCompatActivity() {

    private val pendientes = mutableListOf(
        "Crear AVD de tablet",
        "Leer la guía de ListView",
        "Repasar ConstraintLayout"
    )
    private lateinit var adaptador: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pendientes)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left + 16, systemBars.top + 16, systemBars.right + 16, systemBars.bottom + 16)
            insets
        }

        val etPendiente = findViewById<EditText>(R.id.etPendiente)
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        val lvPendientes = findViewById<ListView>(R.id.lvPendientes)
        val tvVacio = findViewById<TextView>(R.id.tvVacio)

        adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, pendientes)
        lvPendientes.adapter = adaptador
        lvPendientes.emptyView = tvVacio

        btnAgregar.setOnClickListener {
            val texto = etPendiente.text.toString().trim()
            if (texto.isEmpty()) {
                etPendiente.error = getString(R.string.error_pendiente_vacio)
            } else {
                adaptador.add(texto)
                etPendiente.text.clear()
            }
        }

        lvPendientes.setOnItemClickListener { _, _, position, _ ->
            val p = adaptador.getItem(position)
            Toast.makeText(this, getString(R.string.elegiste, p), Toast.LENGTH_SHORT).show()
        }

        lvPendientes.setOnItemLongClickListener { _, _, position, _ ->
            adaptador.remove(adaptador.getItem(position))
            true
        }
    }
}