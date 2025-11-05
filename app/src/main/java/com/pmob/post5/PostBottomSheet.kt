package com.pmob.post5

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.pmob.post5.databinding.BottomSheetPostBinding
import com.pmob.post5.models.Post

class PostBottomSheet : BottomSheetDialogFragment() {

    private var _b: BottomSheetPostBinding? = null
    private val b get() = _b!!

    var onSave: ((Post) -> Unit)? = null
    private var editingPost: Post? = null
    private var pickedImageUri: Uri? = null

    companion object {
        fun newInstance(post: Post, pos: Int): PostBottomSheet {
            val bs = PostBottomSheet()
            bs.editingPost = post
            return bs
        }
    }

    // di dalam class PostBottomSheet
    private val pickLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { pickedUri ->
            pickedImageUri = pickedUri
            b.imgPreview.visibility = View.VISIBLE
            b.imgPreview.setImageURI(pickedUri)
        }
    }


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        _b = BottomSheetPostBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        editingPost?.let { post ->
            b.etUsername.setText(post.username)
            b.etCaption.setText(post.caption)
            post.imageUri?.let {
                pickedImageUri = Uri.parse(it)
                b.imgPreview.visibility = View.VISIBLE
                b.imgPreview.setImageURI(pickedImageUri)
            }
        }

        b.btnPick.setOnClickListener { pickLauncher.launch("image/*") }

        b.btnSave.setOnClickListener {
            val uname = b.etUsername.text.toString()
            val caption = b.etCaption.text.toString()

            if (uname.isBlank() || caption.isBlank()) {
                Toast.makeText(requireContext(), "Isi semua kolom dulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newPost = Post(
                id = editingPost?.id ?: (System.currentTimeMillis() and 0xfffffff).toInt(),
                username = uname,
                caption = caption,
                avatarRes = R.drawable.avatar1,
                imageRes = R.drawable.feed1,
                imageUri = pickedImageUri?.toString()
            )

            onSave?.invoke(newPost)
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
