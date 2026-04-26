package com.example.campo

import java.io.Serializable
data class Parcel(
    val name: String,
    val crop: String,
    val state: String // "Estable", "Medio", or "Urgente"
) : Serializable