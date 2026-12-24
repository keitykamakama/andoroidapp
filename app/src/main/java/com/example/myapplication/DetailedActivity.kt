package com.example.myapplication

import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.content.IntentCompat

class DetailedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detail)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val cityTitle: TextView = findViewById<TextView>(R.id.cityTitleTextView)
        val cityDescription: TextView = findViewById<TextView>(R.id.cityDescriptionTextView)
        val listView = findViewById<ListView>(R.id.imageList)

        val city = IntentCompat.getParcelableExtra(
            intent,
            "CITY",
            City::class.java
        )

        if (city != null) {
            cityTitle.text = city.name
            cityDescription.text = city.description
            listView.adapter = ImageAdapter(this, city.images)
        }

    }
}