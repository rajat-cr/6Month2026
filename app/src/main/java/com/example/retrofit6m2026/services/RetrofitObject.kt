package com.example.retrofit6m2026.services

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET

object RetrofitObject {
    private const val BASE_URL = "https://dummy.restapiexample.com/"

    val api : ApiServices by lazy{
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(ApiServices::class.java)
    }


}

interface ApiServices {

    @GET("api/v1/employees")
    suspend fun getEmployee(): EmployeeData

}