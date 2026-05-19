package com.example.bobsburgersapp
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {
    var characterListResponse: List<Character> by mutableStateOf(listOf())
    var errorMessage: String by mutableStateOf("")

    fun getCharacters() {
        viewModelScope.launch {
            try {
                // Llama al API y guarda la lista
                val characters = RetrofitClient.api.getCharacters()
                characterListResponse = characters
            } catch (e: Exception) {
                errorMessage = e.message.toString()
            }
        }
    }
}