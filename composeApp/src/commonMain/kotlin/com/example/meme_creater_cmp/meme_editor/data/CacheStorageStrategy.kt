package com.example.meme_creater_cmp.meme_editor.data

import com.example.meme_creater_cmp.meme_editor.domain.SaveToStorageStrategy

expect class CacheStorageStrategy: SaveToStorageStrategy {
    override fun getFilePath(fileName: String): String
}