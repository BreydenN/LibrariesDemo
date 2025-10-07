package com.rol.usinglibraries

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rol.usinglibraries.c_alert.CAlertsActivity
import com.rol.usinglibraries.databinding.ActivityMainBinding
import com.rol.usinglibraries.shimmer_effect.ShimmerEffectActivity


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setListeners()
    }

    private fun setListeners() {
        binding.buttonCAlerts.setOnClickListener {
            startActivity(Intent(this, CAlertsActivity::class.java))
        }

        binding.buttonShimmer.setOnClickListener {
            startActivity(Intent(this, ShimmerEffectActivity::class.java))
        }

    }
}