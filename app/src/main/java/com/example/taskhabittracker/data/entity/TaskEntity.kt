package com.example.taskhabittracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String = "",
    val isHabit: Boolean = true,
    val frequency: String = "DAILY",
    val date: String,
    val createdAt: Long = System.currentTimeMillis(),
    val lastCompletedDate: String? = null
)


