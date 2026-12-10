package com.example.examen1t_rodrigofrancoml

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.examen1t_rodrigofrancoml.databinding.ActivityCuidadoDetalleBinding
import com.example.examen1t_rodrigofrancoml.model.CuidadoMascota
class CuidadoDetalleActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CUIDADO = "cuidado"
    }

    private lateinit var binding: ActivityCuidadoDetalleBinding
    private lateinit var cuidado: CuidadoMascota

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCuidadoDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        title = "Detalle del cuidado"

        cuidado = cuidadoRecibido()

        binding.imgDetalle.setImageResource(cuidado.imagenRecurso)
        binding.txtDetNombre.text = cuidado.nombreMascota
        binding.txtDetTipo.text = cuidado.tipoCuidado
        binding.txtDetFechaHora.text = "${cuidado.fecha} · ${cuidado.hora}"
        binding.txtDetNotas.text = cuidado.notas

        // Marcamos el estado actual
        if (cuidado.realizado) binding.rbRealizado.isChecked = true
        else binding.rbPendiente.isChecked = true

        // Confirmar: devuelve el cuidado con el estado elegido
        binding.btnConfirmar.setOnClickListener {
            val actualizado = cuidado.copy(realizado = binding.rbRealizado.isChecked)
            setResult(Activity.RESULT_OK, Intent().putExtra(EXTRA_CUIDADO, actualizado))
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    @Suppress("DEPRECATION")
    private fun cuidadoRecibido(): CuidadoMascota =
        intent.getSerializableExtra(EXTRA_CUIDADO) as CuidadoMascota
}