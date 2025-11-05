package com.pmob.post5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.pmob.post5.adapters.PostAdapter
import com.pmob.post5.adapters.StoryAdapter
import com.pmob.post5.databinding.ActivityMainBinding
import com.pmob.post5.models.Post
import com.pmob.post5.models.Story

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var storyAdapter: StoryAdapter
    private lateinit var postAdapter: PostAdapter
    private val posts = mutableListOf<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStories()
        setupPosts()

        binding.fabAdd.setOnClickListener {
            val bottom = PostBottomSheet()
            bottom.onSave = { newPost ->
                postAdapter.addPost(newPost)
                StorageHelper.savePosts(this, posts)
                binding.rvPosts.scrollToPosition(0)
            }
            bottom.show(supportFragmentManager, "post_bs")
        }
    }

    private fun setupStories() {
        val stories = listOf(
            Story(1, "intan_dwi", R.drawable.avatar1),
            Story(2, "minda_04", R.drawable.avatar2),
            Story(3, "rubi_community", R.drawable.avatar3)
        )
        storyAdapter = StoryAdapter(stories)
        binding.rvStories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvStories.adapter = storyAdapter
    }

    private fun setupPosts() {
        val saved = StorageHelper.loadPosts(this)
        if (saved.isNotEmpty()) {
            posts.addAll(saved)
        } else {
            posts.add(Post(1, "intan_dwi", "Liburan ke pantai 🏖️", R.drawable.avatar1, R.drawable.feed1))
            posts.add(Post(2, "minda_04", "Hari yang menyenangkan! ☀️", R.drawable.avatar2, R.drawable.feed2))
            posts.add(Post(3, "rubi_community", "Edukasi anak SD 💚", R.drawable.avatar3, R.drawable.feed3))
        }

        postAdapter = PostAdapter(posts,
            onEdit = { post, pos ->
                val bottom = PostBottomSheet.newInstance(post, pos)
                bottom.onSave = { updated ->
                    postAdapter.updateAt(pos, updated)
                    StorageHelper.savePosts(this, posts)
                }
                bottom.show(supportFragmentManager, "edit_bs")
            },
            onDelete = { pos ->
                postAdapter.removeAt(pos)
                StorageHelper.savePosts(this, posts)

            })

        binding.rvPosts.layoutManager = LinearLayoutManager(this)
        binding.rvPosts.adapter = postAdapter
    }
}
