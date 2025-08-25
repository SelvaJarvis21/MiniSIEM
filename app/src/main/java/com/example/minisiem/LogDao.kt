// DAO

package com.example.minisiem
import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface LogDao {
    @Insert
    suspend fun insertLog(log: LogEntry)

    @Query("SELECT * FROM logs ORDER BY timestamp DESC")
    fun getAllLogs(): LiveData<List<LogEntry>>
}
