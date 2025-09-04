package com.amuor.recyclerviews.viewmodal

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amuor.recyclerviews.modal.Comment
import com.amuor.recyclerviews.modal.Post
import com.amuor.recyclerviews.repository.PostRespository
import kotlinx.coroutines.launch

class PostsViewModel: ViewModel() {
    val postsLiveData = MutableLiveData<List<Post>>()
    val errorLiveData = MutableLiveData<String>()
    val postLiveData = MutableLiveData<Post>()
    val commentsLiveData = MutableLiveData<List<Comment>>()
    val postRepository = PostRespository()

    fun fetchPosts() {
        viewModelScope.launch {
            val response = postRepository.fetchPosts()
            if (response.isSuccessful) {
                postsLiveData.postValue(response.body())
            } else {
                errorLiveData.postValue(response.errorBody()?.string())
            }
        }
    }

    fun fetchPostById(postId: Int) {
        viewModelScope.launch {
            val response = postRepository.fetchPostById(postId)
            if (response.isSuccessful) {
                postLiveData.postValue(response.body())
            } else {
                errorLiveData.postValue(response.errorBody()?.string())
            }
        }
    }
    fun fetchComments(postId: Int) {
        viewModelScope.launch {
            val response = postRepository.fetchCommentsForPost(postId)
            if (response.isSuccessful) {
                commentsLiveData.postValue(response.body())
            } else {
                errorLiveData.postValue(response.errorBody()?.string())
            }
        }
    }
}
