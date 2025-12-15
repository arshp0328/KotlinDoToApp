package com.example.taskhabittracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskhabittracker.data.db.AppDatabase
import com.example.taskhabittracker.data.entity.TaskEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class TaskViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.getInstance(app).taskDao()

    // Date helpers
    fun todayString(): String = formatDate(0)
    fun tomorrowString(): String = formatDate(1)


    private fun formatDate(offsetDays: Int): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, offsetDays)
        val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return format.format(cal.time)
    }

    private val today = todayString()

    val todayTasks = dao.getTasksForDate(today)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allTasks = dao.getAllTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addTask(
        title: String,
        description: String,
        isHabit: Boolean,
        frequency: String,
        date: String
    ) {
        viewModelScope.launch {
            dao.insertTask(
                TaskEntity(
                    title = title,
                    description = description,
                    isHabit = isHabit,
                    frequency = frequency,
                    date = date
                )
            )
        }
    }

    fun toggleDone(task: TaskEntity) {
        viewModelScope.launch {
            val newDate = if (task.lastCompletedDate == today) null else today
            dao.updateTask(task.copy(lastCompletedDate = newDate))
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch { dao.deleteTask(task) }
    }
}
