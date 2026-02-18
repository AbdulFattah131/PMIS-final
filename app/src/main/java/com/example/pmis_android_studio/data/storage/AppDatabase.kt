package com.example.pmis_android_studio.data.storage

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.pmis_android_studio.data.models.*

@Database(
    entities = [TaskModel::class, AiRequestModel::class, TransactionModel::class, NoteModel::class,  WellnessEntryModel::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
    abstract fun aiRequestDao(): AiRequestDao
    abstract fun transactionDao(): TransactionDao
    abstract fun noteDao(): NoteDao
    abstract fun wellnessDao(): WellnessDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "pmis_database"
                )
                    .fallbackToDestructiveMigration() // reset DB if schema changes (for dev)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
