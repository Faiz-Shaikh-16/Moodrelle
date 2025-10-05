package com.faiz.moodrelle

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.faiz.moodrelle.databinding.ActivityActivitiesBinding

class ActivitiesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityActivitiesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityActivitiesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mood = intent.getStringExtra("EXTRA_MOOD")

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnNext.setOnClickListener {
            val selectedActivities = ArrayList<String>()
            if (binding.cbReading.isChecked) selectedActivities.add("Reading")
            if (binding.cbWalking.isChecked) selectedActivities.add("Walking")
            if (binding.cbCooking.isChecked) selectedActivities.add("Cooking")
            if (binding.cbExercising.isChecked) selectedActivities.add("Exercising")
            if (binding.cbMeditating.isChecked) selectedActivities.add("Meditating")
            if (binding.cbWorking.isChecked) selectedActivities.add("Working")
            if (binding.cbSocializing.isChecked) selectedActivities.add("Socializing")
            if (binding.cbCreating.isChecked) selectedActivities.add("Creating")
            if (binding.cbRelaxing.isChecked) selectedActivities.add("Relaxing")
            if (binding.cbLearning.isChecked) selectedActivities.add("Learning")

            if (selectedActivities.isNotEmpty()) {
                val intent = Intent(this, InspirationActivity::class.java)
                intent.putExtra("EXTRA_MOOD", mood)
                intent.putStringArrayListExtra("EXTRA_ACTIVITIES", selectedActivities)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please select at least one activity", Toast.LENGTH_SHORT).show()
            }
        }
    }
}