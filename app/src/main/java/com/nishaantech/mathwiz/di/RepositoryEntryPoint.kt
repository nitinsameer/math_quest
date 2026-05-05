package com.nishaantech.mathwiz.di

import com.nishaantech.mathwiz.data.PlayerRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Hilt entry point for accessing repositories in composables that don't use ViewModels.
 * 
 * Usage:
 * ```kotlin
 * val repo = EntryPointAccessors.fromApplication(
 *     context.applicationContext,
 *     RepositoryEntryPoint::class.java
 * ).playerRepository()
 * ```
 */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface RepositoryEntryPoint {
    fun playerRepository(): PlayerRepository
}
