package com.example.actev2

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ClientesAdapter(
    private val context: Context,
    private val clientes: MutableList<Cliente>,
    private val dbHelper: DBHelper,
    private val onClienteEliminado: () -> Unit // callback para actualizar contador
) : RecyclerView.Adapter<ClientesAdapter.ClienteViewHolder>() {

    // ViewHolder para almacenar referencias a las vistas del ítem
    inner class ClienteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(R.id.tvNombre)
        val email: TextView = view.findViewById(R.id.tvEmail)
        val telefono: TextView = view.findViewById(R.id.tvTelefono)
        val btnEliminar: Button = view.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClienteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cliente, parent, false)
        return ClienteViewHolder(view)
    }

    override fun onBindViewHolder(holder: ClienteViewHolder, position: Int) {
        val cliente = clientes[position]

        holder.nombre.text = cliente.nombre
        holder.email.text = cliente.email
        holder.telefono.text = cliente.telefono

        // Acción para editar al pulsar el ítem completo
        holder.itemView.setOnClickListener {
            val intent = Intent(context, ClienteFormActivity::class.java)
            intent.putExtra("id", cliente.id)
            intent.putExtra("nombre", cliente.nombre)
            intent.putExtra("email", cliente.email)
            intent.putExtra("telefono", cliente.telefono)
            context.startActivity(intent)
        }

        // Acción para eliminar al pulsar el botón eliminar
        holder.btnEliminar.setOnClickListener {
            AlertDialog.Builder(context)
                .setTitle("Eliminar cliente")
                .setMessage("¿Seguro que deseas eliminar a ${cliente.nombre}?")
                .setPositiveButton("Sí") { _, _ ->
                    dbHelper.eliminarCliente(cliente.id)
                    clientes.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, clientes.size)
                    onClienteEliminado()  // actualizar contador y vista
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    override fun getItemCount(): Int = clientes.size
}
