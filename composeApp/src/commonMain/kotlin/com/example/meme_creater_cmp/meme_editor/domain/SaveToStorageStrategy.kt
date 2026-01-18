package com.example.meme_creater_cmp.meme_editor.domain

interface SaveToStorageStrategy {
    fun getFilePath(fileName: String): String
}