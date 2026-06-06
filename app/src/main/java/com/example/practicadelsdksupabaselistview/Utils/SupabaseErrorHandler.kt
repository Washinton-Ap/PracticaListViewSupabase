package com.example.practicadelsdksupabaselistview.Utils

import android.content.Context
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import io.github.jan.supabase.exceptions.RestException

object SupabaseErrorHandler {

    fun show(context: Context, e: RestException) {
        show(context, e.message ?: "Error desconocido")
    }

    fun show(context: Context, message: String) {
        MaterialAlertDialogBuilder(context)
            .setTitle("Error")
            .setMessage(message)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}
