package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponseMyPets(
    val results:List<MyPets>,

)
