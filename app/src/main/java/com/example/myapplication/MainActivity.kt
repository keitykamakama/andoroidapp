package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.annotation.UiContext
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

        // city
        val cities = resources.getStringArray(R.array.city)
        val citiesDescriptions = resources.getStringArray(R.array.city_descriptions)

        // lappeenranta
        val lpnIds = resources.getStringArray(R.array.img_lpn_ids)
        val lpnTitles = resources.getStringArray((R.array.img_lpn_titles))
        val lpnDescriptions = resources.getStringArray((R.array.img_lpn_descriptions))

        // tampere
        val tmpIds = resources.getStringArray(R.array.img_tmp_ids)
        val tmpTitles = resources.getStringArray((R.array.img_tmp_titles))
        val tmpDescriptions = resources.getStringArray((R.array.img_tmp_descriptions))

        // helsinki
        val hlsIds = resources.getStringArray(R.array.img_hls_ids)
        val hlsTitles = resources.getStringArray((R.array.img_hls_titles))
        val hlsDescriptions = resources.getStringArray((R.array.img_hls_descriptions))

        // tallinn
        val tlnIds = resources.getStringArray(R.array.img_tln_ids)
        val tlnTitles = resources.getStringArray((R.array.img_tln_titles))
        val tlnDescriptions = resources.getStringArray((R.array.img_tln_descriptions))

        val cityInfo: List<City> = cities.mapIndexed { i, cityName ->
            City(
                name = cityName,
                description = citiesDescriptions[i],
                when (cityName) {
                    "Lappeennranta" ->
                }
//                images = .mapIndexed( j, id ->
//            CityImage(
//                id = lpnIds[j],
//                title = lpnTitles[j],
//                description = lpnDescriptions[j]
//            )
                )
            )
        }
        val decideBtn: Button = findViewById<Button>(R.id.decideBtn)
        val buttons = listOf<View>(
            findViewById(R.id.LappeenrantaBtn),
            findViewById(R.id.TanpereBtn),
            findViewById(R.id.HelsinkiBtn),
            findViewById(R.id.TalinnBtn)
        )
        val intent = Intent(this, DetailedActivity::class.java)
        var selectedBtn: View = buttons[0]

        // forgive only one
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