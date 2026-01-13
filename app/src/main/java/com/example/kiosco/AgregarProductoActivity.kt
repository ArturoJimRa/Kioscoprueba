package com.example.kiosco

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.kiosco.data.ProductoRepository
import com.example.kiosco.model.Producto

class AgregarProductoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_producto)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etPrecio = findViewById<EditText>(R.id.etPrecio)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val precio = etPrecio.text.toString().toDoubleOrNull()

            if (nombre.isNotEmpty() && precio != null) {
                ProductoRepository.productos.add(
                    Producto(nombre, precio)
                )
                Toast.makeText(this, "Producto agregado", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
