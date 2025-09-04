package com.amuor.recyclerviews.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.amuor.recyclerviews.modal.Post
import com.amuor.recyclerviews.R
import com.amuor.recyclerviews.api.ApiClient
import com.amuor.recyclerviews.api.ApiInterface
import com.amuor.recyclerviews.viewmodal.PostsViewModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PostActivity : AppCompatActivity() {
    lateinit var rvPost: RecyclerView
    val postViewModel:PostsViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_post)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onResume() {
        super.onResume()
        rvPost = findViewById(R.id.rvPosts)
        rvPost.layoutManager = LinearLayoutManager(this)

        postViewModel.fetchPosts()
        postViewModel.postsLiveData.observe(this, { posts ->
            displayPosts(posts)
        })

        postViewModel.errorLiveData.observe(this, { error ->
            Toast.makeText(baseContext, error, Toast.LENGTH_LONG).show()
        })

    }

    fun displayPosts(postList: List<Post>){
        val postsAdapter = PostsRvAdapter(this,postList)
        rvPost.adapter = postsAdapter
    }}

