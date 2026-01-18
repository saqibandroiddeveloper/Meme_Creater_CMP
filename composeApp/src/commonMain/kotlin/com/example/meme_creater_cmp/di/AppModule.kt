package com.example.meme_creater_cmp.di

import com.example.meme_creater_cmp.meme_editor.presentation.MemeEditorViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

expect val platformAppModule: org.koin.core.module.Module
val appModule = module {
    viewModelOf(::MemeEditorViewModel)
    includes(platformAppModule)
}