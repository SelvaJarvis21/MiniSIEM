package com.example.minisiem



import androidx.lifecycle.LiveData

class LogRepository(private val logDao: LogDao) {
    val allLogs: LiveData<List<LogEntry>> = logDao.getAllLogs()

    suspend fun insert(log: LogEntry) {
        logDao.insertLog(log)
    }
}
