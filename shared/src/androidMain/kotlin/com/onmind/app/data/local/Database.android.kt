package com.onmind.app.data.local

import android.content.Context
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver

fun getDatabaseBuilder(context: Context, databaseName: String = "onmind.db"): RoomDatabase.Builder<OnMindDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath(databaseName)

    return Room.databaseBuilder<OnMindDatabase>(context = appContext, name = dbFile.absolutePath).setDriver(BundledSQLiteDriver())
}

object DatabaseProvider {

    @Volatile
    private var instance: OnMindDatabase? = null

    fun getDatabase(context: Context): OnMindDatabase {
        return instance ?: synchronized(this) {
            instance ?: getRoomDatabase(getDatabaseBuilder(context))
                .also {
                instance = it
            }
        }
    }
}