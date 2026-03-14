package com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.R
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.adapter.ProductAdapter
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.databinding.FragmentMainBinding
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.viewmodel.ProductViewModel

class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProductViewModel by viewModels()
    private lateinit var adapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()

        binding.btnGoToForm.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_formFragment)
        }

        if (viewModel.products.value == null) {
            viewModel.loadProducts()
        }
    }

    private fun setupRecyclerView() {
        adapter = ProductAdapter(emptyList()) { product ->
            val bundle = bundleOf("product" to product)
            findNavController().navigate(R.id.action_mainFragment_to_detailFragment, bundle)
        }
        binding.rvProducts.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProducts.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.products.observe(viewLifecycleOwner) { products ->
            adapter.updateList(products)
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.isVisible = isLoading
            binding.rvProducts.isVisible = !isLoading
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}