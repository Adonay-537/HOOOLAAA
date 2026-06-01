package com.example.com.pdm0126.tareapre2nav.data.dto

import com.example.com.pdm0126.tareapre2nav.model.Post
import kotlinx.serialization.Serializable

@Serializable
data class PostDto(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)

@Serializable
data class CreatePostRequestDto(
    val title: String,
    val body: String,
    val userId: Int
)


fun PostDto.toModel(): Post {
    return Post(
        id = id,
        title = title,
        body = body
    )
}