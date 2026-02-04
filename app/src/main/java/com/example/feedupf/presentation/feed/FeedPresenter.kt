package com.example.feedupf.presentation.feed

import android.os.Handler
import android.os.Looper
import com.example.feedupf.data.mock.MockPostsDataSource
import com.example.feedupf.model.Post

class FeedPresenter : FeedContract.Presenter {

    private var view: FeedContract.View? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    override fun attach(view: FeedContract.View) {
        this.view = view
    }

    override fun detach() {
        view = null
    }

    override fun loadPosts() {
        view?.showLoading()

        mainHandler.postDelayed({
            val result = MockPostsDataSource.getPosts()

            result.onSuccess { posts ->
                if (posts.isEmpty()) view?.showEmpty() else view?.showPosts(posts)
            }.onFailure { error ->
                view?.showError(error.message ?: "Unknown error")
            }
        }, 400)
    }

    override fun onRetryClicked() {
        loadPosts()
    }

    override fun onPostClicked(post: Post) {
        view?.navigateToDetails(post.id)
    }

    override fun onCreateClicked() {
        view?.navigateToCreate()
    }
}
