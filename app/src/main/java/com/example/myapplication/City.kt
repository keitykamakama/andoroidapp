package com.example.myapplication

@Parcelize
data class City(
    val name: String,
    val description: String,
    val images: List<Image>
)

data class Image(
    val id: Int,
    val title: String,
    val description: String
)
