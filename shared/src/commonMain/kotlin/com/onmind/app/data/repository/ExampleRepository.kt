package com.onmind.app.data.repository

import com.onmind.app.data.local.dao.ExampleDao
import com.onmind.app.data.local.entity.ExampleEntity

class ExampleRepository(
    private val dao: ExampleDao
) {

    suspend fun insert(value: String): Long {
        return dao.insert(ExampleEntity(value = value))
    }

    suspend fun getAll(): List<ExampleEntity> {
        return dao.getAll()
    }

    suspend fun getById(id: Long): ExampleEntity? {
        return dao.getById(id)
    }

    suspend fun deleteAll() {
        dao.deleteAll()
    }
}