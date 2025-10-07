package com.rol.usinglibraries.shimmer_effect

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.rol.usinglibraries.databinding.ActivityShimmerEffectBinding


class ShimmerEffectActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShimmerEffectBinding
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShimmerEffectBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setFunctions()
    }

    private fun setFunctions(){
        setupRecyclerView()
        simulatedDataLoad()
        setListeners()
    }

    private fun setListeners(){
        binding.imageViewBack.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView(){
        adapter = ProductAdapter()
        binding.recyclerView.adapter = adapter
    }

    private fun simulatedDataLoad(){
        Handler(Looper.getMainLooper()).postDelayed({
            val product = listOf(
                Product(1, "Cóctel 1", "Delicioso trago tropical"),
                Product(2, "Coctel 2", "Refrescante y frutal"),
                Product(3, "Cóctel 3", "Ideal para fiestas"),
                Product(4, "Cóctel 4", "Con toque de hierbas")
            )

            adapter.submitList(product)
            binding.linearLoading.visibility = View.GONE

        }, 4000)
    }

    override fun onResume() {
        super.onResume()
        binding.linearLoading.visibility = View.VISIBLE
    }
}