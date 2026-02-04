package com.example.feedupf.presentation.feed

import com.example.feedupf.model.Post

interface FeedContract {

    interface View {
        fun showLoading()
        fun showPosts(posts: List<Post>)
        fun showEmpty()
        fun showError(message: String)

        fun navigateToDetails(postId: Int)
        fun navigateToCreate()
    }

    interface Presenter {
        fun attach(view: View)
        fun detach()

        fun loadPosts()
        fun onRetryClicked()
        fun onPostClicked(post: Post)
        fun onCreateClicked()
    }
}
