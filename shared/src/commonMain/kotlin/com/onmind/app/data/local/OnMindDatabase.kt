package com.onmind.app.data.local

import androidx.room3.ConstructedBy
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor
import com.onmind.app.data.local.dao.ExampleDao
import com.onmind.app.data.local.entity.ExampleEntity

@Database(
    entities = [ExampleEntity::class],
    version = 1,
    exportSchema = true
)
@ConstructedBy(OnMindDatabaseConstructor::class)
abstract class OnMindDatabase : RoomDatabase() {

    abstract fun exampleDao(): ExampleDao
}

@Suppress("KotlinNoActualForExpect")
expect object OnMindDatabaseConstructor :
    RoomDatabaseConstructor<OnMindDatabase> {

    override fun initialize(): OnMindDatabase
}
