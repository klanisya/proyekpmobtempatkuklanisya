package com.klanisya.proyekpmobtempatku

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Museum(
    val nama: String,
    val deskripsi: String,
    val gambarResId: Int,
    val latitude: Double,
    val longitude: Double,
    val alamat: String
) : Parcelable
