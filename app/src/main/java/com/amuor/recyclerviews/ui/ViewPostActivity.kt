package com.amuor.recyclerviews.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.amuor.recyclerviews.R
import com.amuor.recyclerviews.databinding.ActivityViewPostBinding
import com.amuor.recyclerviews.viewmodal.PostsViewModel

class ViewPostActivity : AppCompatActivity() {

    private var postId = 0
    private val postViewModel: PostsViewModel by viewModels()
    private lateinit var binding: ActivityViewPostBinding
    private lateinit var commentsAdapter: CommentRvAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityViewPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (intent.extras != null) {
            postId = intent.extras!!.getInt("POST_ID")
            Toast.makeText(this, "Post ID: $postId", Toast.LENGTH_SHORT).show()
        }

        // Setup RecyclerView
        binding.rvComments.layoutManager = LinearLayoutManager(this)
        commentsAdapter = CommentRvAdapter(emptyList())
        binding.rvComments.adapter = commentsAdapter
    }

    override fun onResume() {
        super.onResume()
        postViewModel.fetchPostById(postId)
        postViewModel.fetchComments(postId)

        postViewModel.postLiveData.observe(this, { post ->
            displayPost(post)
        })

        postViewModel.commentsLiveData.observe(this, { comments ->
            commentsAdapter.updateComments(comments)
        })

        postViewModel.errorLiveData.observe(this, { err ->
            Toast.makeText(this, err, Toast.LENGTH_SHORT).show()
        })
    }

    private fun displayPost(post: com.daniella.recyclerviews.modal.Post) {
        binding.tvPostTitle.text = post.title
        binding.tvPostBody.text = post.body
    }
}
