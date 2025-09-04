package com.amuor.recyclerviews.repository

import com.amuor.recyclerviews.api.ApiClient
import com.amuor.recyclerviews.api.ApiInterface
import com.amuor.recyclerviews.modal.Comment
import com.amuor.recyclerviews.modal.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class PostRespository {
    val  retrofit = ApiClient.buildApiClient(ApiInterface::class.java)
    suspend fun fetchPosts():Response<List<Post>>{
        return withContext(Dispatchers .IO){
            retrofit.getPosts()
        }
    }
    suspend fun fetchPostById(postId:Int):Response<Post>{
        return  withContext(Dispatchers.IO){
            retrofit.getPostsById(postId)
        }
    }

    suspend fun fetchCommentsForPost(postId:Int):Response<List<Comment>>{
        return  withContext(Dispatchers.IO){
            retrofit.getCommentsForPost(postId)
        }
    }
}