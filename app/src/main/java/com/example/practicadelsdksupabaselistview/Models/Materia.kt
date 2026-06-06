package com.example.practicadelsdksupabaselistview.Models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Materia(
    val id: Long = 0,
    @SerialName("nombre") val nombre: String? = null,
    @SerialName("nivel")  val nivel:  Int?    = null
)
