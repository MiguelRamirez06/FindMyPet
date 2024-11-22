package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class PetType(
    val id:Int,
    val tipo:String
)
