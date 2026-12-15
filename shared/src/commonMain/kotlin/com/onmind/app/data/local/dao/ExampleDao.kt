package com.onmind.app.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import com.onmind.app.data.local.entity.ExampleEntity

@Dao
interface ExampleDao {

    @Insert
    suspend fun insert(entity: ExampleEntity): Long

    @Query("SELECT * FROM examples")
    suspend fun getAll(): List<ExampleEntity>

    @Query("SELECT * FROM examples WHERE id = :id")
    suspend fun getById(id: Long): ExampleEntity?

    @Query("DELETE FROM examples")
    suspend fun deleteAll()
}