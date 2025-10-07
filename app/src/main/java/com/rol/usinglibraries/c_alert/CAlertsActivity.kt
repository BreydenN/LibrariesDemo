package com.rol.usinglibraries.c_alert

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.rol.alertsdialogkotlin.ErrorActivity
import com.rol.alertsdialogkotlin.LoadingActivity
import com.rol.alertsdialogkotlin.SuccessActivity
import com.rol.usinglibraries.databinding.ActivityCalertsBinding

class CAlertsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalertsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalertsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setListeners()
    }

    private fun setListeners(){
        binding.buttonShowLoading.setOnClickListener {
            LoadingActivity.showLoadingDialog(this)
            Handler(Looper.getMainLooper()).postDelayed({
                LoadingActivity.closeLoadingDialog()
            }, 2500)
        }

        binding.buttonShowSuccess.setOnClickListener {
            SuccessActivity.showSuccessDialog(this)
        }

        binding.buttonShowError.setOnClickListener {
            ErrorActivity.showErrorDialog(this)
        }

        binding.imageViewBack.setOnClickListener {
            finish()
        }
    }
}