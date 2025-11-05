package com.pmob.post5.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.pmob.post5.databinding.ItemStoryBinding
import com.pmob.post5.models.Story

class StoryAdapter(private val stories: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.ViewHolder>() {

    inner class ViewHolder(val b: ItemStoryBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(s: Story) {
            b.tvUsername.text = s.username
            Glide.with(b.root.context)
                .load(s.avatarRes)
                .apply(RequestOptions.circleCropTransform())
                .into(b.imgStory)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val b = ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(b)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(stories[position])
    }

    override fun getItemCount() = stories.size
}
