package com.amuor.recyclerviews.api

import com.amuor.recyclerviews.modal.Comment
import com.amuor.recyclerviews.modal.Post
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface {
    @GET("posts")
    suspend fun getPosts(): Response<List<Post>>
    @GET("/posts/{postId}")
    suspend fun getPostsById(@Path("postId") postId: Int): Response<Post>
    @GET("posts/{postId}/comments")
    suspend fun getCommentsForPost(@Path("postId") postId: Int): Response<List<Comment>>

}