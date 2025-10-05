package com.faiz.moodrelle

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.faiz.moodrelle.databinding.ActivityColorBinding

class ColorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityColorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityColorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mood = intent.getStringExtra("EXTRA_MOOD")
        val activities = intent.getStringArrayListExtra("EXTRA_ACTIVITIES")
        val inspiration = intent.getStringExtra("EXTRA_INSPIRATION")

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnNext.setOnClickListener {
            val selectedId = binding.rgColor.checkedRadioButtonId
            if (selectedId != -1) {
                val selectedRadioButton = findViewById<RadioButton>(selectedId)
                val color = selectedRadioButton.text.toString()

                val intent = Intent(this, SummaryActivity::class.java)
                intent.putExtra("EXTRA_MOOD", mood)
                intent.putStringArrayListExtra("EXTRA_ACTIVITIES", activities)
                intent.putExtra("EXTRA_INSPIRATION", inspiration)
                intent.putExtra("EXTRA_COLOR", color)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please select a color", Toast.LENGTH_SHORT).show()
            }
        }
    }
}