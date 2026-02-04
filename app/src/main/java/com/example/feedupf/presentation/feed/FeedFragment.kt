package com.example.feedupf.presentation.feed

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.feedupf.R
import com.example.feedupf.databinding.FragmentFeedBinding
import com.example.feedupf.model.Post

class FeedFragment : Fragment(R.layout.fragment_feed), FeedContract.View {

    private var _binding: FragmentFeedBinding? = null
    private val binding get() = _binding!!

    private val presenter: FeedContract.Presenter = FeedPresenter()
    private lateinit var adapter: PostAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentFeedBinding.bind(view)

        adapter = PostAdapter { post -> presenter.onPostClicked(post) }

        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        binding.retryButton.setOnClickListener { presenter.onRetryClicked() }
        binding.fabCreate.setOnClickListener { presenter.onCreateClicked() }

        presenter.attach(this)
        presenter.loadPosts()
    }

    override fun onDestroyView() {
        presenter.detach()
        _binding = null
        super.onDestroyView()
    }

    override fun showLoading() {
        binding.progress.visibility = View.VISIBLE
        binding.recycler.visibility = View.GONE
        binding.emptyText.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
    }

    override fun showPosts(posts: List<Post>) {
        adapter.submitList(posts)
        binding.progress.visibility = View.GONE
        binding.recycler.visibility = View.VISIBLE
        binding.emptyText.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
    }

    override fun showEmpty() {
        binding.progress.visibility = View.GONE
        binding.recycler.visibility = View.GONE
        binding.emptyText.visibility = View.VISIBLE
        binding.errorLayout.visibility = View.GONE
    }

    override fun showError(message: String) {
        binding.errorText.text = message
        binding.progress.visibility = View.GONE
        binding.recycler.visibility = View.GONE
        binding.emptyText.visibility = View.GONE
        binding.errorLayout.visibility = View.VISIBLE
    }

    override fun navigateToDetails(postId: Int) {
        val bundle = Bundle().apply { putInt("postId", postId) }
        findNavController().navigate(R.id.action_feedFragment_to_detailsFragment, bundle)
    }

    override fun navigateToCreate() {
        findNavController().navigate(R.id.action_feedFragment_to_createEditFragment)
    }
}
