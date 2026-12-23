package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class ImageAdapter(
    private val context: Content,
    private val images: List<CityImage>
): BaseAdapter() {
    override fun getCount(): Int {
        return images.size
    }

    override fun getItem(position: Int): Any? {
        return images[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }
    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(
            R.layout.activity_detail,
            parent,
            false
        )
        val imageView: ImageView = view.findViewById<ImageView>(R.id.imageView)
        val titleTextView: TextView = view.findViewById<TextView>(R.id.imageTitleTextView)
        val descriptionTextView: TextView = view.findViewById<TextView>(R.id.imageDescriptionTextView)

        imageView.setImageResource(images[position].id)
        titleTextView.setText(images[position].title)
        descriptionTextView.setText(images[position].description)

        return view
    }
}