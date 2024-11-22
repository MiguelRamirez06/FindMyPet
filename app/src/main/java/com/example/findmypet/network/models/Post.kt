package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class Post(
    val id:Int,
    val idMascota:Int,
    val ubicacion:String,
    val descripcion:String,
    val esActiva:Int,
    val pet:MyPets
)
