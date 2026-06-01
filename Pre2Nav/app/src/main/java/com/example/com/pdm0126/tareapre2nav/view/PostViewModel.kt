package com.example.com.pdm0126.tareapre2nav.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.com.pdm0126.tareapre2nav.data.repository.PostApiRepository
import com.example.com.pdm0126.tareapre2nav.data.repository.PostRepository
import com.example.com.pdm0126.tareapre2nav.model.Post
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val repository: PostRepository = PostApiRepository()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts = _posts.asStateFlow()

    private val _loading = MutableStateFlow(true)
    val loading = _loading.asStateFlow()

    private val _refreshing = MutableStateFlow(false)
    val refreshing = _refreshing.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _saveMessage = MutableStateFlow<String?>(null)
    val saveMessage = _saveMessage.asStateFlow()

    init { loadPosts() }

    fun loadPosts() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            repository.getPosts()
                .onSuccess { data -> _posts.value = data }
                .onFailure { e -> _error.value = e.message }
            _loading.value = false
        }
    }

    fun refreshPosts() {
        viewModelScope.launch {
            _refreshing.value = true
            repository.getPosts()
                .onSuccess { data -> _posts.value = data }
            _refreshing.value = false
        }
    }

    fun createPost(title: String, body: String) {
        viewModelScope.launch {
            _loading.value = true
            repository.createPost(title, body)
                .onSuccess { post ->
                    val currentList = _posts.value.toMutableList()
                    currentList.add(0, post) // Inserción local
                    _posts.value = currentList
                    _saveMessage.value = "Post creado exitosamente con ID ${post.id}"
                }
                .onFailure { e -> _saveMessage.value = "Error: ${e.message}" }
            _loading.value = false
        }
    }

    fun clearSaveMessage() { _saveMessage.value = null }
}
