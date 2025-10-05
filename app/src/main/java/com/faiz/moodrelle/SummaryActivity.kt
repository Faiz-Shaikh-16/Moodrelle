package com.faiz.moodrelle

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.faiz.moodrelle.databinding.ActivitySummaryBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SummaryActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySummaryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySummaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get all the data from the intent
        val mood = intent.getStringExtra("EXTRA_MOOD")
        val activities = intent.getStringArrayListExtra("EXTRA_ACTIVITIES")
        val inspiration = intent.getStringExtra("EXTRA_INSPIRATION")
        val color = intent.getStringExtra("EXTRA_COLOR")

        // format the activities list into a readable string
        val activitiesString = activities?.joinToString(", ") ?: "nothing"   //exercing, reading, cooking

        // final summary text
        val summaryText = "You felt $mood today, " +
                "enjoyed $activitiesString, " +
                "embraced '$inspiration', " +
                "and connected with the $color tone."

        binding.tvSummary.text = summaryText

        binding.btnSave.setOnClickListener {
            // Build the string to be saved in history
            val historyEntry = createHistoryEntry(mood, activities, inspiration, color)

            // Save the string to SharedPreferences
            saveEntryToHistory(historyEntry)

            Toast.makeText(this, "Summary saved to history!", Toast.LENGTH_SHORT).show()

        }

        binding.btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Clear the back stack so pressing back from home doesn't go back into the summary
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        binding.btnBack.setOnClickListener {
            finish() // This takes you to the previous screen (MoodActivity)
        }
    }

    private fun createHistoryEntry(mood: String?, activities: ArrayList<String>?, inspiration: String?, color: String?): String {
        // Get current date and format it
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val currentDate = sdf.format(Date())

        // Format for history screen
        return "[$currentDate] Mood: $mood, Activities: $activities, Inspiration: $inspiration, Color: $color"
    }

    private fun saveEntryToHistory(entry: String) {
        // Get SharedPreferences instance
        val sharedPreferences = getSharedPreferences("MoodrelleHistory", Context.MODE_PRIVATE)

        // Get existing history (or a new empty set if none exists)
        val historySet = sharedPreferences.getStringSet("history_entries", mutableSetOf())?.toMutableSet() ?: mutableSetOf()

        // Add the new entry
        historySet.add(entry)

        // Save the updated set back to SharedPreferences
        sharedPreferences.edit().putStringSet("history_entries", historySet).apply()
    }


}