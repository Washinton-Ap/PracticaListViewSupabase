package com.example.practicadelsdksupabaselistview

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.ListView
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practicadelsdksupabaselistview.Adapters.AlumnoAdapter
import com.example.practicadelsdksupabaselistview.Models.Alumno
import com.example.practicadelsdksupabaselistview.Models.Materia
import com.example.practicadelsdksupabaselistview.Services.SupabaseManager
import com.example.practicadelsdksupabaselistview.Utils.SupabaseErrorHandler
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class mainContenedores : AppCompatActivity() {

    private lateinit var actvListaNiveles:  AutoCompleteTextView
    private lateinit var actvListaMaterias: AutoCompleteTextView
    private lateinit var lvAlumnos:         ListView
    private lateinit var progressBar:       ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_contenedores)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val sb = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(sb.left, sb.top, sb.right, sb.bottom)
            insets
        }

        actvListaNiveles  = findViewById(R.id.actvListaNiveles)
        actvListaMaterias = findViewById(R.id.actvListaMaterias)
        lvAlumnos         = findViewById(R.id.lvAlumnos)
        progressBar       = findViewById(R.id.progressBar)

        // Spinner 1: Semestre → cargar materias
        actvListaNiveles.setOnItemClickListener { _, _, position, _ ->
            actvListaMaterias.setText("", false)
            lvAlumnos.adapter = null
            cargarMaterias(position + 1)
        }

        // Spinner 2: Materia → cargar alumnos
        actvListaMaterias.setOnItemClickListener { _, _, _, _ ->
            cargarAlumnos()
        }
    }

    private fun cargarMaterias(nivel: Int) {
        lifecycleScope.launch {
            mostrarProgreso(true)
            val lstNombres = ArrayList<String>()
            try {
                val resultado = SupabaseManager.client
                    .from("materias")
                    .select {
                        filter { eq("nivel", nivel) }
                        order("nombre", Order.ASCENDING)
                    }
                    .decodeList<Materia>()

                resultado.forEach { lstNombres.add(it.nombre ?: "") }

            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@mainContenedores, e)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@mainContenedores, "Error de conexión: ${e.message}")
            } finally {
                mostrarProgreso(false)
                actvListaMaterias.setAdapter(
                    ArrayAdapter(this@mainContenedores,
                        android.R.layout.simple_spinner_dropdown_item, lstNombres)
                )
            }
        }
    }

    private fun cargarAlumnos() {
        lifecycleScope.launch {
            mostrarProgreso(true)
            var lstAlumnos = ArrayList<Alumno>()
            try {
                lstAlumnos = ArrayList(
                    SupabaseManager.client
                        .from("alumnos")
                        .select { order("nombres", Order.ASCENDING) }
                        .decodeList<Alumno>()
                )
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@mainContenedores, e)
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@mainContenedores, "Error de conexión: ${e.message}")
            } finally {
                mostrarProgreso(false)
                lvAlumnos.adapter = AlumnoAdapter(this@mainContenedores, lstAlumnos)
            }
        }
    }

    private fun mostrarProgreso(mostrar: Boolean) {
        progressBar.visibility = if (mostrar) View.VISIBLE else View.GONE
    }
}
