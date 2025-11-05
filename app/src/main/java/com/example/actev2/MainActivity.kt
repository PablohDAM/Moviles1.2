package com.example.actev2

import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import android.text.Editable
import android.text.TextWatcher
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var clientesOriginal: MutableList<Cliente>
    private lateinit var clientesFiltrados: MutableList<Cliente>
    private lateinit var dbHelper: DBHelper
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: ClientesAdapter
    private lateinit var tvCounter: TextView
    private lateinit var etBuscar: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializa botón para añadir clientes
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        btnAgregar.setOnClickListener {
            startActivity(Intent(this, ClienteFormActivity::class.java))
        }

        // Inicializar los widgets
        tvCounter = findViewById(R.id.tvCounter)
        etBuscar = findViewById(R.id.etBuscar)
        recycler = findViewById(R.id.recyclerView)

        // Inicializar la base de datos
        dbHelper = DBHelper(this)

        // Cargar y filtrar clientes
        clientesOriginal = dbHelper.listarClientes()
        clientesFiltrados = clientesOriginal.toMutableList()

        adapter = ClientesAdapter(this, clientesFiltrados, dbHelper) {
            // Callback para actualizar el contador después de eliminar
            actualizarVista()
        }
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        // Búsqueda en tiempo real
        etBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filtrarClientes(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        actualizarVista()
    }

    override fun onResume() {
        super.onResume()
        // Recargar los datos al volver a la pantalla principal
        clientesOriginal = dbHelper.listarClientes()
        filtrarClientes(etBuscar.text.toString())
    }

    private fun filtrarClientes(query: String) {
        val texto = query.lowercase().trim()
        clientesFiltrados.clear()
        clientesFiltrados.addAll(
            clientesOriginal.filter {
                it.nombre.lowercase().contains(texto) ||
                        it.email.lowercase().contains(texto)
            }
        )
        adapter.notifyDataSetChanged()
        actualizarVista()
    }

    fun actualizarVista() {
        val emptyView = findViewById<View>(R.id.emptyView)
        tvCounter.text = "Clientes: ${clientesFiltrados.size}"
        if (clientesFiltrados.isEmpty()) {
            emptyView.visibility = View.VISIBLE
            recycler.visibility = View.GONE
        } else {
            emptyView.visibility = View.GONE
            recycler.visibility = View.VISIBLE
        }
    }
}
