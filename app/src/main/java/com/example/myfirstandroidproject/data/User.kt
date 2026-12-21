package com.example.myfirstandroidproject.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val mail: String,
    val progress: Int
) : Parcelable {

}