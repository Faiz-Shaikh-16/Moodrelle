package com.faiz.moodrelle

import android.R
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.faiz.moodrelle.databinding.ActivityMoodBinding

class MoodActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMoodBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoodBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val moods = arrayOf("Happy", "Sad", "Excited", "Calm", "Anxious", "Grateful", "Tired")

        val adapter = ArrayAdapter(this, R.layout.simple_dropdown_item_1line, moods)

        binding.acMood.setAdapter(adapter)

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnNext.setOnClickListener {
            val mood = binding.acMood.text.toString().trim()

            if (mood.isNotEmpty()) {
                val intent = Intent(this, ActivitiesActivity::class.java)
                intent.putExtra("EXTRA_MOOD", mood)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please enter your mood", Toast.LENGTH_SHORT).show()
            }
        }
    }
}