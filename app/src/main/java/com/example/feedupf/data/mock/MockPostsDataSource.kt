package com.example.feedupf.data.mock

import com.example.feedupf.model.Post

object MockPostsDataSource {

    // Set true to see the error state
    private const val SIMULATE_ERROR = false

    // Set true to see the empty state
    private const val SIMULATE_EMPTY = false

    fun getPosts(): Result<List<Post>> {
        if (SIMULATE_ERROR) return Result.failure(RuntimeException("Simulated error"))
        if (SIMULATE_EMPTY) return Result.success(emptyList())

        val posts = (1..12).map { id ->
            Post(
                id = id,
                title = "Post #$id",
                body = "This is a mock post body for item #$id. MVP lesson 1."
            )
        }
        return Result.success(posts)
    }
}
