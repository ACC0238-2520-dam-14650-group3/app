package com.example.app_nango.modelo.response

import com.example.app_nango.modelo.beans.Post
import com.example.app_nango.modelo.beans.RegisterData
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface WebService {


    /*
    @POST("api/profiles")
    suspend fun register(@Body request: RegisterData): Response<RegisterData>
    */




    @GET("posts/{id}")
    suspend fun getPostId(@Path("id")id:Int): Response<Post>

}