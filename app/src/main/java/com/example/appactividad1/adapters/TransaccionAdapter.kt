package com.example.appactividad1.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.appactividad1.R
import com.example.appactividad1.entities.Transaccion

class TransaccionAdapter(private val transacciones: List<Transaccion>) :
    RecyclerView.Adapter<TransaccionAdapter.TransaccionViewHolder>() {

    class TransaccionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvMonto: TextView = itemView.findViewById(R.id.tvMonto)
        val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)
        val tvObservacion: TextView = itemView.findViewById(R.id.tvObservacion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransaccionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaccion, parent, false)
        return TransaccionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TransaccionViewHolder, position: Int) {
        val transaccion = transacciones[position]

        // Título
        holder.tvObservacion.text = transaccion.observacion

        // Fecha
        holder.tvFecha.text = "${transaccion.fecha}"

        // Monto
        holder.tvMonto.text = "S/ ${transaccion.monto}"

        // Color: Azul = ingreso, Rojo = egreso
        holder.tvMonto.setTextColor(
            if (transaccion.esIngreso) Color.BLUE else Color.RED
        )
    }

    override fun getItemCount(): Int = transacciones.size
}
