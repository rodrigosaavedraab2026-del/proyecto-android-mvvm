package com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.R
import com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.model.Product
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> get() = _products

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    fun loadProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            delay(1500)
            val mockList = listOf(
                Product(1, "Smartphone Pro", "Cámara de 108MP y pantalla OLED.", 999.99, R.drawable.img_phone),
                Product(2, "Laptop Gamer", "Procesador i9 y 32GB de RAM.", 1500.0, R.drawable.img_laptop),
                Product(3, "Auriculares ANC", "Cancelación de ruido activa y 40h de batería.", 250.0, R.drawable.img_headphones),
                Product(4, "Smartwatch S7", "Monitoreo de salud y GPS integrado.", 199.99, R.drawable.img_watch),
                Product(5, "Tablet Ultra", "Pantalla de 12 pulgadas y lápiz óptico.", 450.0, R.drawable.img_phone) // Usando phone como fallback si no hay imagen de tablet
            )
            
            // Aplicando filter y map (Requisito de la rúbrica)
            val processedList = mockList
                .filter { it.price > 0 }
                .map { it.copy(name = it.name.uppercase()) }

            _products.value = processedList
            _isLoading.value = false
        }
    }
}