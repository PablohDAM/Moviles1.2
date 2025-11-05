package com.example.actev2

import android.util.Patterns
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ClienteFormActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private var clienteId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cliente_form)

        dbHelper = DBHelper(this)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etTelefono = findViewById<EditText>(R.id.etTelefono)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnAtras = findViewById<Button>(R.id.btnAtras)

        btnAtras.setOnClickListener {
            // Solo cierra esta actividad sin guardar nada
            finish()
        }

        clienteId = intent.getIntExtra("id", -1).takeIf { it != -1 }
        etNombre.setText(intent.getStringExtra("nombre"))
        etEmail.setText(intent.getStringExtra("email"))
        etTelefono.setText(intent.getStringExtra("telefono"))



        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val tel = etTelefono.text.toString().trim()

            if (nombre.isEmpty() || email.isEmpty() || tel.length < 9 || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Por favor, introduce datos válidos.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (clienteId == null) {
                dbHelper.insertarCliente(Cliente(nombre = nombre, email = email, telefono = tel))
                Toast.makeText(this, "Cliente añadido", Toast.LENGTH_SHORT).show()
            } else {
                dbHelper.actualizarCliente(Cliente(clienteId!!, nombre, email, tel))
                Toast.makeText(this, "Cliente actualizado", Toast.LENGTH_SHORT).show()
            }
            finish()
        }
    }
}