package com.example.minisiem

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LogViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: LogRepository
    val allLogs: LiveData<List<LogEntry>>

    init {
        val logDao = AppDatabase.getDatabase(application).logDao()
        repository = LogRepository(logDao)
        allLogs = repository.allLogs
    }

    fun insert(log: LogEntry) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(log)
    }
}
