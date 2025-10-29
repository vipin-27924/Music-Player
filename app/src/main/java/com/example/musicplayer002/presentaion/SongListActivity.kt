package com.example.musicplayer002.presentaion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.musicplayer002.ui.Screens.SongItem
import com.example.musicplayer002.ui.Screens.SongList
import com.example.musicplayer002.ui.theme.MusicPlayer002Theme

class SongListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        }
    }
}