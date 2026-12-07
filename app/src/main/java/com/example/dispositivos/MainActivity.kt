package com.example.dispositivos

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var rv: RecyclerView
    private lateinit var btnModo: MaterialButton
    private lateinit var adaptador: DispositivoAdapter
    private var enLista = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left + v.paddingLeft,
                systemBars.top + v.paddingTop,
                systemBars.right + v.paddingRight,
                systemBars.bottom + v.paddingBottom
            )
            insets
        }

        rv = findViewById(R.id.rvDispositivos)
        btnModo = findViewById(R.id.btnModo)
        val btnPendientes = findViewById<MaterialButton>(R.id.btnPendientes)
        val etNuevo = findViewById<EditText>(R.id.etNuevo)
        val btnAgregar = findViewById<MaterialButton>(R.id.btnAgregar)

        adaptador = DispositivoAdapter(
            datos = Catalogo.dispositivos.toMutableList(),
            alTocar = { d ->
                val intent = Intent(this, DetalleActivity::class.java).apply {
                    putExtra(DetalleActivity.EXTRA_NOMBRE, d.nombre)
                    putExtra(DetalleActivity.EXTRA_DESCRIPCION, d.descripcion)
                    putExtra(DetalleActivity.EXTRA_ICONO, d.icono)
                }
                startActivity(intent)
            },
            alQuitar = { eliminado, pos ->
                actualizarTitulo()
                Snackbar.make(rv, "Eliminado: ${eliminado.nombre}", Snackbar.LENGTH_LONG)
                    .setAction("Deshacer") {
                        adaptador.insertarEn(pos, eliminado)
                        actualizarTitulo()
                    }
                    .show()
            }
        )

        rv.adapter = adaptador
        actualizarTitulo()

        enLista = savedInstanceState?.getBoolean("enLista", true) ?: true
        aplicarModo()

        btnModo.setOnClickListener {
            enLista = !enLista
            aplicarModo()
        }

        btnPendientes.setOnClickListener {
            startActivity(Intent(this, pendientesActivity::class.java))
        }

        btnAgregar.setOnClickListener {
            val nombre = etNuevo.text.toString().trim()
            if (nombre.isEmpty()) {
                etNuevo.error = getString(R.string.pista_nuevo)
                return@setOnClickListener
            }
            adaptador.agregar(
                Dispositivo(
                    nombre,
                    getString(R.string.descripcion_nueva),
                    R.drawable.ic_telefono
                )
            )
            rv.scrollToPosition(0)
            etNuevo.text.clear()
            actualizarTitulo()
        }
    }

    private fun aplicarModo() {
        rv.layoutManager = if (enLista) {
            LinearLayoutManager(this)
        } else {
            GridLayoutManager(this, resources.getInteger(R.integer.columnas))
        }
        btnModo.text = getString(if (enLista) R.string.ver_cuadricula else R.string.ver_lista)
    }

    private fun actualizarTitulo() {
        title = "Dispositivos (${adaptador.itemCount})"
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("enLista", enLista)
    }
}
