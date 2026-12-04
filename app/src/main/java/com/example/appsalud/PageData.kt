package com.example.appsalud.model

import androidx.annotation.DrawableRes

data class PageData(
    @DrawableRes val image: Int,
    val title: String,
    val description: String
)