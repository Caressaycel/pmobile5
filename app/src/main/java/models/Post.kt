package com.pmob.post5.models

import com.pmob.post5.R

data class Post(
    var id: Int,
    var username: String,
    var caption: String,
    var avatarRes: Int = R.drawable.avatar1,
    var imageRes: Int = R.drawable.feed1,
    var imageUri: String? = null
)
