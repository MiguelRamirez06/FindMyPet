package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class ApiResposePetType(
    val results:List<PetType>, //el "result es del nombre del arreglo que contenga a los objetos
)
