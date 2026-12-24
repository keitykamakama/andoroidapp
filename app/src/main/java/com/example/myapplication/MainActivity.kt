package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.let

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
        var typedArray = resources.obtainTypedArray((R.array.img_lpn_ids))
        val lpnIds = IntArray(typedArray.length()) { index ->
            typedArray.getResourceId(index, 0)
        }
        typedArray.recycle()
        val lpnTitles = resources.getStringArray((R.array.img_lpn_titles))
        val lpnDescriptions = resources.getStringArray((R.array.img_lpn_descriptions))
        val lpnImages: List<Image> = createImages(lpnIds, lpnTitles, lpnDescriptions)

        // tampere
        typedArray = resources.obtainTypedArray(R.array.img_tmp_ids)
        val tmpIds = IntArray(typedArray.length()) { index ->
            typedArray.getResourceId(index, 0)
        }
        typedArray.recycle()
        val tmpTitles = resources.getStringArray((R.array.img_tmp_titles))
        val tmpDescriptions = resources.getStringArray((R.array.img_tmp_descriptions))
        val tmpImages: List<Image> = createImages(tmpIds, tmpTitles, tmpDescriptions)

        // helsinki
        typedArray = resources.obtainTypedArray((R.array.img_hls_ids))
        val hlsIds = IntArray(typedArray.length()) { index ->
            typedArray.getResourceId(index, 0)
        }
        typedArray.recycle()
        val hlsTitles = resources.getStringArray((R.array.img_hls_titles))
        val hlsDescriptions = resources.getStringArray((R.array.img_hls_descriptions))
        val hlsImages: List<Image> = createImages(hlsIds, hlsTitles, hlsDescriptions)

        // tallinn
        typedArray = resources.obtainTypedArray((R.array.img_tln_ids))
        val tlnIds = IntArray(typedArray.length()) { index ->
            typedArray.getResourceId(index, 0)
        }
        typedArray.recycle()
        val tlnTitles = resources.getStringArray((R.array.img_tln_titles))
        val tlnDescriptions = resources.getStringArray((R.array.img_tln_descriptions))
        val tlnImages: List<Image> = createImages(tlnIds, tlnTitles, tlnDescriptions)

        val cityInfos: List<City> = cities.mapIndexed { i, cityName ->
            City(
                name = cityName,
                description = citiesDescriptions[i],
                images = when (cityName) {
                    "Lappeenranta" -> lpnImages
                    "Tampere" -> tmpImages
                    "Helsinki" -> hlsImages
                    "Tallinn" -> tlnImages
                    else -> emptyList()
                }
            )
        }

        val decideBtn: Button = findViewById<Button>(R.id.decideBtn)
        val buttons = listOf<View>(
            findViewById(R.id.LappeenrantaBtn),
            findViewById(R.id.TanpereBtn),
            findViewById(R.id.HelsinkiBtn),
            findViewById(R.id.TalinnBtn)
        )
        var selectedIndex: Int? = null

        // forgive only one
        buttons.forEachIndexed { index, button ->
            button.setOnClickListener {
                selectedIndex?.let {
                    buttons[it].isSelected = false
                }
                button.isSelected = true
                selectedIndex = index
            }
        }

        decideBtn.setOnClickListener {
            selectedIndex?.let {
                openCityDetail(cityInfos[it])
            }
        }
    }
    private fun createImages(
        ids: IntArray,
        titles: Array<String>,
        descriptions: Array<String>
    ): List<Image> {
        return ids.mapIndexed { index, id ->
            Image(
                id = id,
                title = titles[index],
                description = descriptions[index]
            )
        }
    }
    private fun openCityDetail(
        city: City
    ) {
        val intent = Intent(this, DetailedActivity::class.java)

        intent.putExtra("CITY", city)

        startActivity(intent)
    }
}