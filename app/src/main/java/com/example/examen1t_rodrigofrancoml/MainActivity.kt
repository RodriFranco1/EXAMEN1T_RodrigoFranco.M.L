package com.example.examen1t_rodrigofrancoml

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examen1t_rodrigofrancoml.databinding.ActivityMainBinding
import com.example.examen1t_rodrigofrancoml.model.CuidadoMascota
import com.example.examen1t_rodrigofrancoml.repository.CuidadoRepository

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CuidadoAdapter

    // Lista que se muestra, ya ordenada
    private val listaVisible = mutableListOf<CuidadoMascota>()

    // Recibe el cuidado nuevo desde NuevoCuidadoActivity
    private val nuevoLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                cuidadoDeResultado(result.data, NuevoCuidadoActivity.EXTRA_CUIDADO)?.let { nuevo ->
                    CuidadoRepository.insertar(nuevo)
                    refrescarLista()
                }
            }
        }

    // Recibe el cuidado actualizado desde CuidadoDetalleActivity
    private val detalleLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                cuidadoDeResultado(result.data, CuidadoDetalleActivity.EXTRA_CUIDADO)?.let { actualizado ->
                    CuidadoRepository.actualizar(actualizado)
                    refrescarLista()
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        title = "PetCare"

        // Datos de ejemplo (solo la primera vez)
        CuidadoRepository.inicializarDatosEjemplo()

        // Al pulsar una fila, abrimos el detalle
        adapter = CuidadoAdapter(listaVisible) { cuidado ->
            val intent = Intent(this, CuidadoDetalleActivity::class.java)
                .putExtra(CuidadoDetalleActivity.EXTRA_CUIDADO, cuidado)
            detalleLauncher.launch(intent)
        }
        binding.recyclerCuidados.layoutManager = LinearLayoutManager(this)
        binding.recyclerCuidados.adapter = adapter

        // Deslizar hacia abajo: reordena y oculta el indicador
        binding.swipeRefresh.setOnRefreshListener {
            refrescarLista()
            binding.swipeRefresh.isRefreshing = false
        }

        refrescarLista()
    }

    // Copia la lista ordenada del repositorio y redibuja
    private fun refrescarLista() {
        listaVisible.clear()
        listaVisible.addAll(CuidadoRepository.ordenados())
        adapter.notifyDataSetChanged()
    }

    // Lee el CuidadoMascota del resultado de otra pantalla
    @Suppress("DEPRECATION")
    private fun cuidadoDeResultado(data: Intent?, clave: String): CuidadoMascota? =
        data?.getSerializableExtra(clave) as? CuidadoMascota

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_anadir -> {
                nuevoLauncher.launch(Intent(this, NuevoCuidadoActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}