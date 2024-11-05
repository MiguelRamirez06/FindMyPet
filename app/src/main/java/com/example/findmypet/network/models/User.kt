package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class User (
    val id:Int,
    val idPersona:Int,
    val usuario:String,
    val contrasena:String,
    val nombreUsuario:String,
)
