package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class Person(
    val id:Int,
    val nombre:String,
    val primerApellido:String,
    val segundoApellido:String?,
    val correo:String,
    val domicilio:String?,
    val telefono:String,
)
