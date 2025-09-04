package com.amuor.recyclerviews.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//Converter factory - Translates the json files to Kotlin objects

object ApiClient {
//    creates a new Retrofit builder instance.
    val retrofit = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com")
//    sets the base URL for all API requests
        .addConverterFactory(GsonConverterFactory.create())
        .build()
//    adds a converter factory using Gson to automatically convert JSON responses from the API into Kotlin objects.
    fun <T> buildApiClient(apiInterface: Class<T>): T {
        return retrofit.create(apiInterface)
    }
}
