package com.example.meme_creater_cmp.di

import com.example.meme_creater_cmp.meme_editor.data.CacheStorageStrategy
import com.example.meme_creater_cmp.meme_editor.data.PlatformMemeExporter
import com.example.meme_creater_cmp.meme_editor.domain.MemeExporter
import com.example.meme_creater_cmp.meme_editor.domain.SaveToStorageStrategy
import com.example.meme_creater_cmp.meme_editor.presentation.util.PlatformShareSheet
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformAppModule = module {
    factoryOf(::PlatformMemeExporter) bind MemeExporter::class
    factoryOf(::CacheStorageStrategy) bind SaveToStorageStrategy::class
    factoryOf(::PlatformShareSheet)
}