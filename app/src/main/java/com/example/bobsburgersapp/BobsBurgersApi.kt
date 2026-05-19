package com.example.bobsburgersapp
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// 1. Interfaz que define la ruta del API
interface BobsBurgersApi {
    @GET("characters/")
    suspend fun getCharacters(): List<Character>
}

// 2. Cliente de Retrofit configurado
object RetrofitClient {
    private const val BASE_URL = "https://bobsburgers-api.herokuapp.com/"

    val api: BobsBurgersApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BobsBurgersApi::class.java)
    }
}
