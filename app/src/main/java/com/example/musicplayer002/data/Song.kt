package com.example.musicplayer002.data

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Song(
    val id : Long,
    val title : String,
    val artist : String,
    val albumID : Long,
    val data : String
): Parcelable
