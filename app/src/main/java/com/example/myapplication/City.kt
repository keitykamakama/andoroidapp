package com.example.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class City(
    val name: String,
    val description: String,
    val images: List<Image>
): Parcelable

@Parcelize
data class Image(
    val id: Int,
    val title: String,
    val description: String
): Parcelable
