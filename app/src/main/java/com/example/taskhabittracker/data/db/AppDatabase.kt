package com.example.taskhabittracker.data.db

import android.app.Application
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.taskhabittracker.data.dao.TaskDao
import com.example.taskhabittracker.data.entity.TaskEntity

@Database(
    entities = [TaskEntity::class],
    version = 2,            // was 1, bump to 2
    exportSchema = false
)

abstract class AppDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(app: Application): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    app,
                    AppDatabase::class.java,
                    "tasks_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }

    }
}
