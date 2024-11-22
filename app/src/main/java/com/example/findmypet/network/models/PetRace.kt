package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class PetRace(
    val id:Int,
    val idTipoMascota:Int,
    val tipo:String,
    val pet_type:PetType
)
