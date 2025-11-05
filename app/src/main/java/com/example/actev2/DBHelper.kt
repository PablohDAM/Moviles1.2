package com.example.actev2

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "clientesDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE clientes (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nombre TEXT NOT NULL, " +
                    "email TEXT NOT NULL, " +
                    "telefono TEXT NOT NULL)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS clientes")
        onCreate(db)
    }

    fun insertarCliente(cliente: Cliente): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("nombre", cliente.nombre)
            put("email", cliente.email)
            put("telefono", cliente.telefono)
        }
        return db.insert("clientes", null, values)
    }

    fun listarClientes(): MutableList<Cliente> {
        val lista = mutableListOf<Cliente>()
        val db = readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM clientes", null)
        if (cursor.moveToFirst()) {
            do {
                val cliente = Cliente(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3)
                )
                lista.add(cliente)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }

    fun actualizarCliente(cliente: Cliente): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("nombre", cliente.nombre)
            put("email", cliente.email)
            put("telefono", cliente.telefono)
        }
        return db.update("clientes", values, "id=?", arrayOf(cliente.id.toString()))
    }

    fun eliminarCliente(id: Int): Int {
        val db = writableDatabase
        return db.delete("clientes", "id=?", arrayOf(id.toString()))
    }
}