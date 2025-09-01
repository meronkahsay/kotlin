package com.gorzo.postscompose.repository

import com.gorzo.postscompose.api.ApiClient
import com.gorzo.postscompose.api.ApiInterface
import com.gorzo.postscompose.model.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class PostRepository {

    val retrofit = ApiClient.buildApiClient(ApiInterface::class.java)
    suspend fun fetchPosts(): Response<List<Post>>{
        return withContext(Dispatchers.IO){
            retrofit.fetchPosts()
        }
    }
}