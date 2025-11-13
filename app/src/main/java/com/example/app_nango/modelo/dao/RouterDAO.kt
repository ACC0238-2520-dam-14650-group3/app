package com.example.app_nango.modelo.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.app_nango.modelo.beans.RouteData


@Dao
interface RouterDAO {
    @Query("SELECT * FROM routes")
    suspend fun getAllRoutes(): List<RouteData>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoute(route: RouteData)

    @Query("DELETE FROM routes")
    suspend fun clearAll()
}