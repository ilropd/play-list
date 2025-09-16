package com.itb.play_music

fun main() {

    //Create song description(s)
    val song1 = Song("singer1", "title1", "style1")
    val song2 = Song("singer2", "title2", "style2")
    val song3 = Song("singer3", "title2", "style3")

    // Create music list
    val songList = SongList()

    // Add songs to music list
    songList.addSong(song1)
    songList.addSong(song2)
    songList.addSong(song3)

    //Play the music
    songList.playMusic()

}