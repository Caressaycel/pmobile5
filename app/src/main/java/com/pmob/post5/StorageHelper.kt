package com.pmob.post5

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.pmob.post5.models.Post

object StorageHelper {
    private const val PREF = "post5_pref"
    private const val KEY_POSTS = "posts_key"

    fun savePosts(ctx: Context, posts: List<Post>) {
        val json = Gson().toJson(posts)
        ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .edit().putString(KEY_POSTS, json).apply()
    }

    fun loadPosts(ctx: Context): MutableList<Post> {
        val json = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .getString(KEY_POSTS, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<Post>>() {}.type
        return Gson().fromJson(json, type)
    }
}
