package com.example.appactividad1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appactividad1.adapters.TransaccionAdapter
import com.example.appactividad1.entities.Transaccion

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //DATOS
        val transacciones = listOf(
            Transaccion("28/08/2025 07:30", "Egreso", "Compra en supermercado", 150.75, false),
            Transaccion("27/08/2025 10:00", "Egreso", "Pago de servicios", 80.50, false),
            Transaccion("26/08/2025 15:45", "Ingreso", "Venta de artículo", 200.0, true)
        )

        val rvTransaccion = findViewById<RecyclerView>(R.id.rvTransacciones)
        rvTransaccion.layoutManager = LinearLayoutManager(this)
        rvTransaccion.adapter = TransaccionAdapter(transacciones)
    }
}
