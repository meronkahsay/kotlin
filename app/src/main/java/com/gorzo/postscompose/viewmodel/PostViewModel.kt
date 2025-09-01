package com.gorzo.postscompose.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gorzo.postscompose.model.Post
import com.gorzo.postscompose.model.UiState
import com.gorzo.postscompose.repository.PostRepository
import kotlinx.coroutines.launch

class PostViewModel: ViewModel() {
    val postRepository = PostRepository()
    private val _posts =MutableLiveData<List<Post>>()
    val posts: LiveData<List<Post>> = _posts
    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    fun fetchPosts(){
        viewModelScope.launch {
           _uiState.value=uiState.value?.copy(isLoading = true)
            val response = postRepository.fetchPosts()
            if(response.isSuccessful){
                _uiState.value = _uiState.value?.copy(success = "Fetched posts successfully", isLoading = false)
                _posts.postValue(response.body())
            }else{
_uiState.value = _uiState.value?.copy(error = response.errorBody()?.string(), isLoading = false)
            }
        }
    }

    }