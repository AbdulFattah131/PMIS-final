package com.example.pmis_android_studio.data.storage

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "pmis_database"
            )
                .fallbackToDestructiveMigration() // auto reset DB on schema change
                .build()
            INSTANCE = instance
            instance
        }
    }
}