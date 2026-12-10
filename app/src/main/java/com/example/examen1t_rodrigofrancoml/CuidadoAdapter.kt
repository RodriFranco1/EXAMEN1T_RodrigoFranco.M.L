package com.example.examen1t_rodrigofrancoml

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.examen1t_rodrigofrancoml.databinding.ItemCuidadoBinding
import com.example.examen1t_rodrigofrancoml.model.CuidadoMascota

class CuidadoAdapter(
    //lista
    private val cuidados: MutableList<CuidadoMascota>,
    //acción al pulsar (para ver detalles)
    private val onClick: (CuidadoMascota) -> Unit
) : RecyclerView.Adapter<CuidadoAdapter.ViewHolder>() {

    // Con ViewBinding (ViewHolder guarda la correlacion)
    class ViewHolder(val binding: ItemCuidadoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCuidadoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = cuidados.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cuidado = cuidados[position]
        val b = holder.binding
        val ctx = b.root.context

        b.imgCuidado.setImageResource(cuidado.imagenRecurso)
        b.txtNombre.text = cuidado.nombreMascota
        b.txtTipo.text = cuidado.tipoCuidado
        b.txtFechaHora.text = "${cuidado.fecha} · ${cuidado.hora}"

        // Colores distintos según el estado
        if (cuidado.realizado) {
            b.txtEstado.text = "Realizado"
            b.txtEstado.setBackgroundColor(ContextCompat.getColor(ctx, R.color.pet_done_container))
            b.txtEstado.setTextColor(ContextCompat.getColor(ctx, R.color.pet_on_done_container))
        } else {
            b.txtEstado.text = "Pendiente"
            b.txtEstado.setBackgroundColor(ContextCompat.getColor(ctx, R.color.pet_pending_container))
            b.txtEstado.setTextColor(ContextCompat.getColor(ctx, R.color.pet_on_pending_container))
        }

        // Pulsar la fila abre el detalle
        b.root.setOnClickListener { onClick(cuidado) }
    }
}