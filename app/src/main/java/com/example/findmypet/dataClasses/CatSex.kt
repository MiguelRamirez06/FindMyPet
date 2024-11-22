package com.example.findmypet.dataClasses

import kotlinx.serialization.Serializable

@Serializable
data class CatSex(
    val id:Int,
    val sexo:String
)
