package com.example.docapp.core.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class doctor(
    val Name: String? = null,
    val Special: String? = null,
    val Address: String? = null,
    val Picture: String? = null,
    val Mobile: String? = null,
    val Website: String? = null,
    val Patients: String? = null,
    val Experience: Int? = null,  // nullable Int
    val Rating: Double? = null    // nullable Double
) : Parcelable
