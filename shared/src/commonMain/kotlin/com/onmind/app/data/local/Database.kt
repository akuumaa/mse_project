package com.onmind.app.data.local

import androidx.room3.RoomDatabase

fun getRoomDatabase(builder: RoomDatabase.Builder<OnMindDatabase>): OnMindDatabase {
    return builder.build()
}