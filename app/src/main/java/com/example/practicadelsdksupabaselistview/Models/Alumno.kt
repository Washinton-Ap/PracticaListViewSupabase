package com.example.practicadelsdksupabaselistview.Models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Alumno(
    val id: Long = 0,
    @SerialName("nombres")  val nombres:  String? = null,
    @SerialName("correo")   val correo:   String? = null,
    @SerialName("telefono") val telefono: String? = null,
    @SerialName("paralelo") val paralelo: String? = null,
    @SerialName("foto")     val foto:     String? = null
)
