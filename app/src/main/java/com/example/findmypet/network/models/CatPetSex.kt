package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class CatPetSex(
    val id:Int,
    val sexo:String
)
