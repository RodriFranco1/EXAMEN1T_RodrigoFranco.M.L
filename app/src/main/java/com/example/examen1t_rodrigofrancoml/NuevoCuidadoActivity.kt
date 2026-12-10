package com.example.examen1t_rodrigofrancoml

import android.app.Activity
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.examen1t_rodrigofrancoml.databinding.ActivityNuevoCuidadoBinding
import com.example.examen1t_rodrigofrancoml.databinding.DialogSeleccionImagenBinding
import com.example.examen1t_rodrigofrancoml.model.CuidadoMascota
import java.util.Calendar

class NuevoCuidadoActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CUIDADO = "cuidado"  // clave para devolver cuidado
    }

    private lateinit var binding: ActivityNuevoCuidadoBinding

    // Valores elegidos (null por defecto)
    private var fechaElegida: String? = null
    private var horaElegida: String? = null
    private var imagenElegida: Int? = null

    private val tipos = listOf("Paseo", "Alimentación", "Veterinario", "Medicación", "Higiene", "Juego")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNuevoCuidadoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        title = "Nuevo cuidado"

        // El Spinner con su adaptador
        binding.spinnerTipo.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tipos)

        binding.btnFecha.setOnClickListener { elegirFecha() }
        binding.btnHora.setOnClickListener { elegirHora() }
        binding.btnSeleccionarImagen.setOnClickListener { elegirImagen() }
        binding.btnGuardar.setOnClickListener { guardar() }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun elegirFecha() {
        val hoy = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, day ->
                // Calendar cuenta los meses desde 0, por eso sumamos 1
                fechaElegida = String.format("%04d-%02d-%02d", year, month + 1, day)
                binding.btnFecha.text = fechaElegida
            },
            hoy.get(Calendar.YEAR), hoy.get(Calendar.MONTH), hoy.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun elegirHora() {
        val ahora = Calendar.getInstance()
        TimePickerDialog(
            this,
            { _, hour, minute ->
                horaElegida = String.format("%02d:%02d", hour, minute)
                binding.btnHora.text = horaElegida
            },
            ahora.get(Calendar.HOUR_OF_DAY), ahora.get(Calendar.MINUTE), true
        ).show()
    }

    // Muestra la cuadrícula de imágenes y guarda la elegida
    private fun elegirImagen() {
        val dialogBinding = DialogSeleccionImagenBinding.inflate(layoutInflater)
        val dialog = AlertDialog.Builder(this)
            .setTitle("Selecciona una imagen")
            .setView(dialogBinding.root)
            .setNegativeButton("Cancelar", null)
            .show()

        val opciones = mapOf(
            dialogBinding.imgGato to R.drawable.ilustracion_gato,
            dialogBinding.imgConejo to R.drawable.ilustracion_conejo,
            dialogBinding.imgLoro to R.drawable.ilustracion_loro,
            dialogBinding.imgPerro to R.drawable.ilustracion_perro,
            dialogBinding.imgTortuga to R.drawable.ilustracion_tortuga,
            dialogBinding.imgHamster to R.drawable.ilustracion_hamster
        )
        opciones.forEach { (boton, recurso) ->
            boton.setOnClickListener {
                imagenElegida = recurso
                binding.imgPreview.setImageResource(recurso)
                dialog.dismiss()
            }
        }
    }

    // Valida los campos y devuelve el cuidado a MainActivity
    private fun guardar() {
        val nombre = binding.etNombre.text.toString().trim()
        val notas = binding.etNotas.text.toString().trim()
        val tipo = binding.spinnerTipo.selectedItem.toString()

        // Si falta un dato, avisamos y no creamos el registro
        if (nombre.isEmpty()) return mostrarError("Introduce el nombre de la mascota")
        val fecha = fechaElegida ?: return mostrarError("Elige una fecha")
        val hora = horaElegida ?: return mostrarError("Elige una hora")
        val imagen = imagenElegida ?: return mostrarError("Selecciona una imagen")

        val nuevo = CuidadoMascota(
            nombreMascota = nombre,
            tipoCuidado = tipo,
            notas = notas,
            fecha = fecha,
            hora = hora,
            imagenRecurso = imagen
        )

        setResult(Activity.RESULT_OK, Intent().putExtra(EXTRA_CUIDADO, nuevo))
        finish()
    }

    private fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}