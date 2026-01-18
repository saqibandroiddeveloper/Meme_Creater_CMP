package com.example.meme_creater_cmp

import androidx.compose.ui.window.ComposeUIViewController
import com.example.meme_creater_cmp.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {

    App()
}