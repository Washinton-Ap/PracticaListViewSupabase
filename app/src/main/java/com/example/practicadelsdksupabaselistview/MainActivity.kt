package com.example.practicadelsdksupabaselistview

import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.practicadelsdksupabaselistview.Models.Alumno
import com.example.practicadelsdksupabaselistview.Services.SupabaseManager
import com.example.practicadelsdksupabaselistview.Utils.SupabaseErrorHandler
import com.google.android.material.progressindicator.CircularProgressIndicator
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val sb = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(sb.left, sb.top, sb.right, sb.bottom)
            insets
        }

        val txtAlumnos       = findViewById<EditText>(R.id.txtAlumnos)
        val progressMaterias = findViewById<CircularProgressIndicator>(R.id.progressMaterias)

        lifecycleScope.launch {
            progressMaterias.visibility = View.VISIBLE
            try {
                val alumnos = SupabaseManager.client
                    .from("alumnos")
                    .select { order("nombres", Order.ASCENDING) }
                    .decodeList<Alumno>()

                txtAlumnos.setText(buildString {
                    for (a in alumnos) {
                        append("Nombres:  ${a.nombres}\n")
                        append("Correo:   ${a.correo}\n")
                        append("Teléfono: ${a.telefono}\n\n")
                    }
                })
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            } catch (e: Exception) {
                txtAlumnos.setText("Error: ${e.message}")
            } finally {
                progressMaterias.visibility = View.GONE
            }
        }
    }
}
