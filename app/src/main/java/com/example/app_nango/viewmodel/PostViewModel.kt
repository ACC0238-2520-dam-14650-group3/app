package com.example.app_nango.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.app_nango.modelo.beans.Post
import com.example.app_nango.modelo.client.RetrofitClient
import com.example.app_nango.modelo.db.AppDataBase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit

class PostViewModel: ViewModel() {

    var post: Post= Post(1,1,"","")

    suspend fun getPost(i:Int){
        val response= RetrofitClient.webService.getPostId(i)
        if (response.body()!=null){
            post=response.body()!!
        }
    }

    fun insertPost(context: Context,post: Post){
        var appDB: AppDataBase= AppDataBase.getDatabase(context)
        GlobalScope.launch(Dispatchers.IO) {
            appDB.postDao().insert(post)

        }

    }

    var listaPost: MutableList<Post> by mutableStateOf(arrayListOf())

    fun listarPost(context: Context){
        var appDB: AppDataBase= AppDataBase.getDatabase(context)
        GlobalScope.launch(Dispatchers.IO) {

            listaPost=appDB.postDao().listaPost().toMutableList()


        }

    }
}