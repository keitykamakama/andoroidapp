package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import android.content.Context
import android.util.Log


class ImageAdapter(
    private val context: Context,
    private val images: List<Image>
): BaseAdapter() {
    override fun getCount(): Int {
        return images.size
    }

    override fun getItem(position: Int): Image {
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
            R.layout.image_item,
            parent,
            false
        )
        val imageView: ImageView = view.findViewById<ImageView>(R.id.imageView)
        val titleTextView: TextView = view.findViewById<TextView>(R.id.imageTitleTextView)
        val descriptionTextView: TextView = view.findViewById<TextView>(R.id.imageDescriptionTextView)
        val image = images[position]

        imageView.setImageResource(image.id)
        titleTextView.text = image.title
        descriptionTextView.text = image.description

        Log.d("ImageAdapter", "id = ${image.id}")
        return view
    }
}