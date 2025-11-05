package com.pmob.post5.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.pmob.post5.databinding.ItemPostBinding
import com.pmob.post5.models.Post

class PostAdapter(
    private val data: MutableList<Post>,
    private val onEdit: (post: Post, pos: Int) -> Unit,
    private val onDelete: (pos: Int) -> Unit
) : RecyclerView.Adapter<PostAdapter.ViewHolder>() {

    inner class ViewHolder(val b: ItemPostBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(p: Post) {
            b.tvUsername.text = p.username
            b.tvCaption.text = p.caption

            Glide.with(b.root.context).load(p.avatarRes).into(b.imgAvatar)
            Glide.with(b.root.context).load(p.imageRes).into(b.imgPost)

            b.btnEdit.setOnClickListener { onEdit(p, bindingAdapterPosition) }
            b.btnDelete.setOnClickListener { onDelete(bindingAdapterPosition) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val b = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(b)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(data[position])
    }

    override fun getItemCount() = data.size

    fun addPost(p: Post) {
        data.add(0, p)
        notifyItemInserted(0)
    }

    fun updateAt(pos: Int, p: Post) {
        if (pos in data.indices) {
            data[pos] = p
            notifyItemChanged(pos)
        }
    }

    fun removeAt(pos: Int) {
        if (pos in data.indices) {
            data.removeAt(pos)
            notifyItemRemoved(pos)
        }
    }
}
