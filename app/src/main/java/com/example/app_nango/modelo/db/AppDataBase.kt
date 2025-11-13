package com.example.app_nango.modelo.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.app_nango.modelo.beans.Post
import com.example.app_nango.modelo.beans.RouteData
import com.example.app_nango.modelo.dao.PostDAO
import com.example.app_nango.modelo.dao.RouterDAO

@Database(entities = [RouteData::class, Post::class], version = 2)
abstract class AppDataBase : RoomDatabase() {

    abstract fun routeDao(): RouterDAO
    abstract fun postDao(): PostDAO

    companion object {
        @Volatile
        private var INSTANCE: AppDataBase? = null

        fun getDatabase(context: Context): AppDataBase {
            val tempInstance = INSTANCE
            if (tempInstance != null) return tempInstance

            synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "app_database"
                )
                    // Esto limpia la base si cambia el esquema (solo para desarrollo)
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                return instance
            }
        }
    }
}
