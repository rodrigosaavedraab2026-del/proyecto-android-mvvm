package com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // El NavHostFragment en activity_main.xml se encarga de la navegación inicial
    }
}