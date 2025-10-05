package com.faiz.moodrelle

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.faiz.moodrelle.databinding.ActivityHistoryBinding

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadHistory()

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnClearHistory.setOnClickListener {
            val sharedPreferences = getSharedPreferences("MoodrelleHistory", Context.MODE_PRIVATE)
            sharedPreferences.edit().remove("history_entries").apply()

            loadHistory()
        }
    }

    private fun loadHistory() {
        val sharedPreferences = getSharedPreferences("MoodrelleHistory", Context.MODE_PRIVATE)
        val historySet = sharedPreferences.getStringSet("history_entries", null)

        if (historySet.isNullOrEmpty()) {
            binding.tvHistoryContent.text = "No history yet."
        } else {
            // Sort the entries by date (descending) and join them with new lines
            val sortedHistory = historySet.sortedDescending()
            binding.tvHistoryContent.text = sortedHistory.joinToString("\n\n")
        }
    }
}