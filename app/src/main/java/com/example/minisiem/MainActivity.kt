package com.example.minisiem

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText



class MainActivity : AppCompatActivity() {
    private lateinit var adapter: LogAdapter
    private val logViewModel: LogViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.logRecyclerView)
        val searchBar = findViewById<EditText>(R.id.searchBar)
        adapter = LogAdapter(emptyList<LogEntry>())
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        logViewModel.allLogs.observe(this) { logs: List<LogEntry> ->
            adapter.updateLogs(logs)
        }

        // 🔎 filter as user types
        searchBar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }
        })

        // Collect logs async
        MainScope().launch {
            val collectedLogs = LogCollector.collectLogs()
            collectedLogs.forEach { log ->
                logViewModel.insert(log)

                // 🚨 Trigger notification if suspicious
                if (log.level == "ERROR" || log.message.contains("failed", ignoreCase = true)) {
                    AlertManager.showAlert(this@MainActivity, log.message)
                }
            }
        }
    }
}



