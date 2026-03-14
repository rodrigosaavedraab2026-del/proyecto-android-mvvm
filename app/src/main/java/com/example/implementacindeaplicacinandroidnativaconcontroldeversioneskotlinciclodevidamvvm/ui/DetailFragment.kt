package com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.databinding.FragmentDetailBinding
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.model.Product

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val product = arguments?.getSerializable("product") as? Product
        product?.let {
            binding.apply {
                tvProductNameDetail.text = it.name
                tvProductPriceDetail.text = "$${it.price}"
                tvProductDescriptionDetail.text = it.description
                ivProductDetail.setImageResource(it.imageRes)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}