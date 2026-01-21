package com.example.mobilecomputingapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val learnMoreButton = findViewById<Button>(R.id.learnMoreButton)
        val applicationsButton = findViewById<Button>(R.id.applicationsButton)
        val advantagesButton = findViewById<Button>(R.id.advantagesButton)

        learnMoreButton.setOnClickListener {
            Toast.makeText(
                this,
                "Mobile computing allows users to stay connected anywhere.",
                Toast.LENGTH_LONG
            ).show()
        }

        applicationsButton.setOnClickListener {
            Toast.makeText(
                this,
                "Applications include mobile banking, e-learning, navigation, and healthcare.",
                Toast.LENGTH_LONG
            ).show()
        }

        advantagesButton.setOnClickListener {
            Toast.makeText(
                this,
                "Advantages include portability, flexibility, and real-time access to information.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
