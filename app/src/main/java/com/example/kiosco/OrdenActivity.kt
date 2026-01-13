package com.example.kiosco

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kiosco.adapter.ProductoAdapter
import com.example.kiosco.data.ProductoRepository
import com.example.kiosco.model.Producto

class OrdenActivity : AppCompatActivity() {

    private val orden = mutableListOf<Producto>()
    private lateinit var txtTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orden)

        txtTotal = findViewById(R.id.txtTotal)

        val recycler = findViewById<RecyclerView>(R.id.recyclerMenu)
        recycler.layoutManager = LinearLayoutManager(this)

        recycler.adapter = ProductoAdapter(
            ProductoRepository.productos
        ) { producto ->
            orden.add(producto)
            actualizarTotal()
        }

        findViewById<TextView>(R.id.btnConfirmar).setOnClickListener {
            orden.clear()
            actualizarTotal()
            Toast.makeText(this, "Orden enviada a cocina", Toast.LENGTH_SHORT).show()
        }
    }

    private fun actualizarTotal() {
        val total = orden.sumOf { producto ->
            producto.precio
        }
        txtTotal.text = "Total: $${total}"
    }
}
