package com.example.examen1t_rodrigofrancoml.repository

import com.example.examen1t_rodrigofrancoml.R
import com.example.examen1t_rodrigofrancoml.model.CuidadoMascota
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale



    // Objeto para hacer que todos los datos estén en memoria
    object CuidadoRepository{
        val cuidados = mutableListOf<CuidadoMascota>()
        private var siguienteId= 1

        // Asigna un id nuevo y guarda el antiguo
        fun insertar(cuidado: CuidadoMascota) {
            cuidados.add(cuidado.copy(id = siguienteId++))
        }

        //Sustiruyre el cuidado con el mismo
        fun actualizar(cuidado: CuidadoMascota) {
            val pos = cuidados.indexOfFirst { it.id == cuidado.id }
            if (pos>= 0) cuidados[pos] = cuidado
        }

        // Como se ordenan del mas reciente al mas viejo
        fun ordenados(): List<CuidadoMascota> =
            cuidados.sortedWith(
                compareBy<CuidadoMascota> {it.realizado}
                    .thenByDescending { "${it.fecha} ${it.hora}" }
            )
        // Datos de ejemplo dados por el profesor

        fun inicializarDatosEjemplo() {
            if (cuidados.isNotEmpty()) return

            insertar(CuidadoMascota(
                nombreMascota = "Luna",
                tipoCuidado = "Paseo",
                notas = "Paseo por el parque y llevar su pelota favorita.",
                fecha = fechaRelativa(0),
                hora = "09:30",
                imagenRecurso = R.drawable.ilustracion_perro
            ))
            insertar(CuidadoMascota(
                nombreMascota = "Milo",
                tipoCuidado = "Alimentación",
                notas = "Ración de comida húmeda y agua fresca.",
                fecha = fechaRelativa(0),
                hora = "13:00",
                imagenRecurso = R.drawable.ilustracion_gato
            ))
            insertar(CuidadoMascota(
                nombreMascota = "Nube",
                tipoCuidado = "Veterinario",
                notas = "Revisión rutinaria. Llevar su cartilla.",
                fecha = fechaRelativa(2),
                hora = "10:15",
                imagenRecurso = R.drawable.ilustracion_conejo
            ))
            insertar(CuidadoMascota(
                nombreMascota = "Luna",
                tipoCuidado = "Medicación",
                notas = "Dosis de ejemplo marcada como realizada.",
                fecha = fechaRelativa(-1),
                hora = "20:00",
                imagenRecurso = R.drawable.ilustracion_perro,
                realizado = true
            ))
            insertar(CuidadoMascota(
                nombreMascota = "Kiwi",
                tipoCuidado = "Alimentación",
                notas = "Fruta fresca y agua limpia para el loro.",
                fecha = fechaRelativa(0),
                hora = "16:30",
                imagenRecurso = R.drawable.ilustracion_loro
            ))
            insertar(CuidadoMascota(
                nombreMascota = "Tina",
                tipoCuidado = "Higiene",
                notas = "Limpiar el terrario y comprobar la zona de calor.",
                fecha = fechaRelativa(1),
                hora = "10:00",
                imagenRecurso = R.drawable.ilustracion_tortuga
            ))
            insertar(CuidadoMascota(
                nombreMascota = "Chispa",
                tipoCuidado = "Juego",
                notas = "Un rato de actividad en su espacio seguro.",
                fecha = fechaRelativa(2),
                hora = "18:00",
                imagenRecurso = R.drawable.ilustracion_hamster
            ))
        }

        // Me tengo q inventar algo pa que funcione fechaRelativa y lo que hice fue transformarlo en " int dias"
        fun fechaRelativa(dias: Int): String {
            val cal = Calendar.getInstance()
            cal.add(Calendar.DAY_OF_YEAR, dias)
            return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
        }



}