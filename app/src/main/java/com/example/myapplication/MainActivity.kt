package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val lappeenranta = City(
            name = "Lappeenranta",
            description = "",
            images = listOf(
                CityImage(
                    id = "",
                    title = "",
                    description = "",
                ),
            )
        )
        val decideBtn: Button = findViewById<Button>(R.id.decideBtn)
        val buttons = listOf<View>(
            findViewById(R.id.LappeenrantaBtn),
            findViewById(R.id.TanpereBtn),
            findViewById(R.id.HelsinkiBtn),
            findViewById(R.id.TalinnBtn)
        )
        val intent = Intent(this, DetailedActivity::class.java)

        var selectedBtn: View = buttons[0]

        buttons.forEach { button ->
            button.setOnClickListener {
                selectedBtn?.isSelected = false
                button.isSelected = true
                selectedBtn = button
            }
        }

        decideBtn.setOnClickListener {
            when(selectedBtn) {
                buttons[0] -> openCityDetail()
                else -> return@setOnClickListener;
            }
        }
    }
}

data class CityImage {
    val id: String
    val title: String
    val description: String
}

data class City {
    val name: String
    val description: String
    val images: List<CityImage>
}

private fun openCityDetail(
    city: City
) {
    val intent = Intent(this, DetailedActivity::class.java)

    intent.putExtra("CITY_NAME", city.name)
    intent.putExtra("CITY_DESCRIPTION", city.description)
    intent.putExtra("IMAGES", city.images)
    intent.putExtra("IMAGE_TITLES", imageTitles)
    intent.putExtra("IMAGE_DESCRIPTIONS", imageDescriptions)

    startActivity(intent)
}