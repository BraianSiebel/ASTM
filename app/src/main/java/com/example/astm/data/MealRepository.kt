package com.example.astm.data

import com.example.astm.model.Meal
import com.seupacote.app.data.MealApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MealRepository {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://www.themealdb.com/api/json/v1/1/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(MealApi::class.java)

    suspend fun fetchMeals(): List<Meal> {
        val response = api.getMeals()
        // Retorna a lista convertida ou uma lista vazia caso seja nulo
        return response.meals?.map { it.toMeal() } ?: emptyList()
    }
}