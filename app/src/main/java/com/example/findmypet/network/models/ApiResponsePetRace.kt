package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponsePetRace(
    val results:List<PetRace>,
)
