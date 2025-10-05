package com.faiz.moodrelle

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.faiz.moodrelle.databinding.ActivityInspirationBinding

class InspirationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInspirationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInspirationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mood = intent.getStringExtra("EXTRA_MOOD")
        val activities = intent.getStringArrayListExtra("EXTRA_ACTIVITIES")

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnNext.setOnClickListener {
            val selectedId = binding.rgInspiration.checkedRadioButtonId
            if (selectedId != -1) {
                val selectedRadioButton = findViewById<RadioButton>(selectedId)
                val inspiration = selectedRadioButton.text.toString()

                val intent = Intent(this, ColorActivity::class.java)
                intent.putExtra("EXTRA_MOOD", mood)
                intent.putStringArrayListExtra("EXTRA_ACTIVITIES", activities)
                intent.putExtra("EXTRA_INSPIRATION", inspiration)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please select an inspiration", Toast.LENGTH_SHORT).show()
            }
        }
    }
}