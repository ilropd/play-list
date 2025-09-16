package com.itb.play_music

class SongList {

    val songList = mutableListOf<Song>()

    fun addSong(song: Song) {
        songList.add(song)
        println("Song ${song.title} of ${song.singer} with style of ${song.style} added to your play list")
    }

    fun playMusic() {
        songList.forEach { song ->
            println("\nNOW PLAYING: song ${song.title} of ${song.singer} with style of ${song.style}")
        }
    }
}