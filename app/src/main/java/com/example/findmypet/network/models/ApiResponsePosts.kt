package com.example.findmypet.network.models

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponsePosts(
    val results:List<Post>
)
