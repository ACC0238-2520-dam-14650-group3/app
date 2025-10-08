package com.example.app_nango.modelo.response

import com.example.app_nango.modelo.beans.Post
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface WebService {



    @GET("posts/{id}")
    suspend fun getPostId(@Path("id")id:Int): Response<Post>

}