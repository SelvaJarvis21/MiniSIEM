// RecyclerView Adapter

package com.example.minisiem   // 👈 only ONE package

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LogAdapter(private var logs: List<LogEntry>) :
    RecyclerView.Adapter<LogAdapter.LogViewHolder>() {

        private var fullLogs: List<LogEntry> = logs

    class LogViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val logMessage: TextView = itemView.findViewById(R.id.logMessage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LogViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.log_item, parent, false)
        return LogViewHolder(view)
    }

    override fun onBindViewHolder(holder: LogViewHolder, position: Int) {
        val log = logs[position]
        holder.logMessage.text = "[${log.level}] ${log.tag}: ${log.message}"

        // 🚨 Rule Engine: simple suspicious log detection
        if (log.level == "ERROR" || log.message.contains("failed", ignoreCase = true)) {
            holder.logMessage.setTextColor(holder.itemView.context.getColor(android.R.color.holo_red_dark))
        } else {
            holder.logMessage.setTextColor(holder.itemView.context.getColor(android.R.color.black))
        }
    }

    override fun getItemCount() = logs.size

    fun updateLogs(newLogs: List<LogEntry>) {
        logs = newLogs
        fullLogs = ArrayList(newLogs)
        notifyDataSetChanged()
    }

    fun filter(query: String){
        logs = if (query.isEmpty()) {
            fullLogs
        } else {
            fullLogs.filter { log ->
                log.message.contains(query, ignoreCase = true) ||
                        log.tag.contains(query, ignoreCase = true) ||
                        log.level.contains(query, ignoreCase = true)
            }
        }
        notifyDataSetChanged()
    }
}
