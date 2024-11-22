package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class User (
    val id:Int,
    val idPersona:Int,
    val usuario:String,
    val nombreUsuario:String?,
    val data_person:Person
)
