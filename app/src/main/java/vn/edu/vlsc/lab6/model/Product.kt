package vn.edu.vlsc.lab6.model

import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String = "",
    @SerializedName("image")
    val imageUrl: String = "",
    val rating: Rating? = null
)

data class Rating(
    val rate: Double,
    val count: Int
)