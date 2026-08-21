package com.example.administraciondefinanzas.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.administraciondefinanzas.R
import com.example.administraciondefinanzas.database.Movimiento

class MovimientoAdapter(private var listaMovimientos: List<Movimiento>) :
    RecyclerView.Adapter<MovimientoAdapter.MovimientoViewHolder>() {

    // 1. Esta clase "sostiene" las cajas de texto de tu diseño item_movimiento.xml
    class MovimientoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tvItemNombre)
        val tvMonto: TextView = itemView.findViewById(R.id.tvItemMonto)
        val tvTipo: TextView = itemView.findViewById(R.id.tvItemTipo)
    }

    // 2. Aquí le decimos qué diseño XML debe "inflar" (dibujar) para cada renglón
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovimientoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movimiento, parent, false)
        return MovimientoViewHolder(view)
    }

    // 3. Aquí es donde la magia ocurre: unimos los datos reales con las cajas de texto
    override fun onBindViewHolder(holder: MovimientoViewHolder, position: Int) {
        val movimiento = listaMovimientos[position]

        holder.tvNombre.text = movimiento.nombre
        // Le agregamos el signo de dólar/peso antes del número para que se vea bien
        holder.tvMonto.text = "$ ${movimiento.monto}"
        holder.tvTipo.text = movimiento.tipo
    }

    // 4. Le dice a la lista cuántos elementos hay en total
    override fun getItemCount(): Int {
        return listaMovimientos.size
    }

    // 5. Una función extra que usaremos para actualizar la lista cuando guardes algo nuevo
    fun actualizarLista(nuevaLista: List<Movimiento>) {
        listaMovimientos = nuevaLista
        // Esto le avisa a Android que los datos cambiaron y debe volver a dibujar la lista
        notifyDataSetChanged()
    }
}