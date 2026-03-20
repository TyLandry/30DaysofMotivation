package com.example.assignment3.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/**
 * Data class representing a day's motivation
 * @param day The day number (1-30)
 * @param titleRes String resource for the motivation title
 * @param quoteRes String resource for the motivation quote
 * @param imageRes Drawable resource for the inspiration image
 */
data class Motivation(
    val day: Int,
    @StringRes val titleRes: Int,
    @StringRes val quoteRes: Int,
    @DrawableRes val imageRes: Int
)

