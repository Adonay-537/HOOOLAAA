package com.example.com.pdm0126.tareapre2nav.data.repository

import com.example.com.pdm0126.tareapre2nav.data.dto.CreatePostRequestDto
import com.example.com.pdm0126.tareapre2nav.data.dto.PostDto
import com.example.com.pdm0126.tareapre2nav.data.dto.toModel
import com.example.com.pdm0126.tareapre2nav.data.network.KtorClient
import com.example.com.pdm0126.tareapre2nav.model.Post
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

interface PostRepository {
    suspend fun getPosts(): Result<List<Post>>
    suspend fun createPost(title: String, body: String): Result<Post>
}

class PostApiRepository : PostRepository {
    override suspend fun getPosts(): Result<List<Post>> {
        return try {
            val response: List<PostDto> = KtorClient.client
                .get("https://jsonplaceholder.typicode.com/posts")
                .body()
            Result.success(response.map { it.toModel() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createPost(title: String, body: String): Result<Post> {
        return try {
            val request = CreatePostRequestDto(title = title, body = body, userId = 1)
            val response: PostDto = KtorClient.client
                .post("https://jsonplaceholder.typicode.com/posts") {
                    contentType(ContentType.Application.Json)
                    setBody(request)
                }.body()
            Result.success(response.toModel())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}