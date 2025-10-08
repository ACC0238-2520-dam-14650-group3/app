package com.example.app_nango.modelo.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.app_nango.modelo.beans.Post

@Dao
interface PostDAO {

    @Query("select*from posts")
    fun listaPost():List<Post>

    @Insert
    fun insert(post: Post)


}