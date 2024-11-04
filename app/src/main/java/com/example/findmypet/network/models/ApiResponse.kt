package com.example.findmypet.network.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse (
    val results:User?, //el "result es del nombre del arreglo que contenga a los objetos
    @SerialName("existUser")
    val existUser:Boolean
)