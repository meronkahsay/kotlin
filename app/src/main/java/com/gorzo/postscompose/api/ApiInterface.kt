package com.gorzo.postscompose.api

import com.gorzo.postscompose.model.Post
import retrofit2.Response
import retrofit2.http.GET

interface ApiInterface {
    @GET("/posts")
    suspend fun fetchPosts(): Response<List<Post>>
    @GET("/posts/{postId")
    suspend fun fetchPostId(postId:Int):Response<Post>
}