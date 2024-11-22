package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class MyPets(
    val id:Int,
    val idUsuario:Int,
    val nombre:String,
    val edad:Int,
    val color:String,
    val url_foto:String?,
    //val estaPerdido:Boolean,
    val idCrypt:String,
    val race: PetRace,
    val sex: CatPetSex
)
