package com.example.minisiem


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader

object LogCollector {
    suspend fun collectLogs(): List<LogEntry> = withContext(Dispatchers.IO) {
        val logs = mutableListOf<LogEntry>()

        try {
            val process = Runtime.getRuntime().exec("logcat -d") // dump logs
            val bufferedReader = BufferedReader(InputStreamReader(process.inputStream))

            bufferedReader.forEachLine { line ->
                val level = when {
                    line.contains(" E ") -> "ERROR"
                    line.contains(" W ") -> "WARN"
                    line.contains(" I ") -> "INFO"
                    else -> "DEBUG"
                }
                logs.add(
                    LogEntry(
                        timestamp = System.currentTimeMillis(),
                        tag = "Logcat",
                        message = line.take(200), // truncate long logs
                        level = level
                    )
                )
            }
        } catch (e: Exception) {
            logs.add(
                LogEntry(
                    timestamp = System.currentTimeMillis(),
                    tag = "Collector",
                    message = "Error collecting logs: ${e.message}",
                    level = "ERROR"
                )
            )
        }
        logs
    }
}
