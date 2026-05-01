package com.nishaantech.mathwiz.ui.theme

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class ThemeViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockContext: Context
    private lateinit var viewModel: ThemeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockContext = mockk(relaxed = true)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `activeTheme defaults to CLASSIC theme`() = runTest {
        // Arrange
        val mockDataStore = mockk<DataStore<Preferences>>(relaxed = true)
        val prefsFlow = MutableStateFlow<Preferences>(mockk(relaxed = true))
        coEvery { mockDataStore.data } returns prefsFlow.asStateFlow()

        // Act
        viewModel = ThemeViewModel(mockContext)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.activeTheme.value)
        assertEquals("CLASSIC", viewModel.activeTheme.value.key.name)
    }

    @Test
    fun `activeTheme has valid colors`() = runTest {
        // Arrange
        val mockDataStore = mockk<DataStore<Preferences>>(relaxed = true)
        val prefsFlow = MutableStateFlow<Preferences>(mockk(relaxed = true))
        coEvery { mockDataStore.data } returns prefsFlow.asStateFlow()

        // Act
        viewModel = ThemeViewModel(mockContext)
        advanceUntilIdle()

        // Assert
        val theme = viewModel.activeTheme.value
        assertNotNull(theme.colors.bgPrimary)
        assertNotNull(theme.colors.textPrimary)
        assertNotNull(theme.colors.accentPrimary)
    }

    @Test
    fun `activeTheme has valid label`() = runTest {
        // Arrange
        val mockDataStore = mockk<DataStore<Preferences>>(relaxed = true)
        val prefsFlow = MutableStateFlow<Preferences>(mockk(relaxed = true))
        coEvery { mockDataStore.data } returns prefsFlow.asStateFlow()

        // Act
        viewModel = ThemeViewModel(mockContext)
        advanceUntilIdle()

        // Assert
        val theme = viewModel.activeTheme.value
        assertEquals("Classic", theme.label)
    }

    @Test
    fun `activeTheme has valid emoji`() = runTest {
        // Arrange
        val mockDataStore = mockk<DataStore<Preferences>>(relaxed = true)
        val prefsFlow = MutableStateFlow<Preferences>(mockk(relaxed = true))
        coEvery { mockDataStore.data } returns prefsFlow.asStateFlow()

        // Act
        viewModel = ThemeViewModel(mockContext)
        advanceUntilIdle()

        // Assert
        val theme = viewModel.activeTheme.value
        assertEquals("🧙", theme.emoji)
    }

    @Test
    fun `activeTheme has valid radii`() = runTest {
        // Arrange
        val mockDataStore = mockk<DataStore<Preferences>>(relaxed = true)
        val prefsFlow = MutableStateFlow<Preferences>(mockk(relaxed = true))
        coEvery { mockDataStore.data } returns prefsFlow.asStateFlow()

        // Act
        viewModel = ThemeViewModel(mockContext)
        advanceUntilIdle()

        // Assert
        val theme = viewModel.activeTheme.value
        assertNotNull(theme.radii.card)
        assertNotNull(theme.radii.btn)
        assertNotNull(theme.radii.pill)
    }

    @Test
    fun `activeTheme has valid nav emojis`() = runTest {
        // Arrange
        val mockDataStore = mockk<DataStore<Preferences>>(relaxed = true)
        val prefsFlow = MutableStateFlow<Preferences>(mockk(relaxed = true))
        coEvery { mockDataStore.data } returns prefsFlow.asStateFlow()

        // Act
        viewModel = ThemeViewModel(mockContext)
        advanceUntilIdle()

        // Assert
        val theme = viewModel.activeTheme.value
        assertNotNull(theme.navEmojis.home)
        assertNotNull(theme.navEmojis.progress)
        assertNotNull(theme.navEmojis.profile)
    }

    @Test
    fun `all theme keys are valid`() {
        // Arrange & Act
        val themes = AppThemes.getAllThemes()

        // Assert
        assertEquals(5, themes.size)
        assertEquals(ThemeKey.CLASSIC, themes[0].key)
        assertEquals(ThemeKey.SPACE, themes[1].key)
        assertEquals(ThemeKey.CARTOONISH, themes[2].key)
        assertEquals(ThemeKey.JUNGLE, themes[3].key)
        assertEquals(ThemeKey.CANDY, themes[4].key)
    }

    @Test
    fun `getTheme returns correct theme for each key`() {
        // Arrange & Act & Assert
        assertEquals(ThemeKey.CLASSIC, AppThemes.getTheme(ThemeKey.CLASSIC).key)
        assertEquals(ThemeKey.SPACE, AppThemes.getTheme(ThemeKey.SPACE).key)
        assertEquals(ThemeKey.CARTOONISH, AppThemes.getTheme(ThemeKey.CARTOONISH).key)
        assertEquals(ThemeKey.JUNGLE, AppThemes.getTheme(ThemeKey.JUNGLE).key)
        assertEquals(ThemeKey.CANDY, AppThemes.getTheme(ThemeKey.CANDY).key)
    }

    @Test
    fun `SPACE theme has correct properties`() {
        // Arrange & Act
        val theme = AppThemes.SPACE

        // Assert
        assertEquals(ThemeKey.SPACE, theme.key)
        assertEquals("Space Galaxy", theme.label)
        assertEquals("🌌", theme.emoji)
        assertNotNull(theme.colors)
        assertNotNull(theme.radii)
        assertNotNull(theme.navEmojis)
    }

    @Test
    fun `CARTOONISH theme has correct properties`() {
        // Arrange & Act
        val theme = AppThemes.CARTOONISH

        // Assert
        assertEquals(ThemeKey.CARTOONISH, theme.key)
        assertEquals("Bright & Cartoonish", theme.label)
        assertEquals("☀️", theme.emoji)
        assertNotNull(theme.colors)
        assertNotNull(theme.radii)
        assertNotNull(theme.navEmojis)
    }

    @Test
    fun `JUNGLE theme has correct properties`() {
        // Arrange & Act
        val theme = AppThemes.JUNGLE

        // Assert
        assertEquals(ThemeKey.JUNGLE, theme.key)
        assertEquals("Jungle Explorer", theme.label)
        assertEquals("🌿", theme.emoji)
        assertNotNull(theme.colors)
        assertNotNull(theme.radii)
        assertNotNull(theme.navEmojis)
    }

    @Test
    fun `CANDY theme has correct properties`() {
        // Arrange & Act
        val theme = AppThemes.CANDY

        // Assert
        assertEquals(ThemeKey.CANDY, theme.key)
        assertEquals("Candy Shop", theme.label)
        assertEquals("🍭", theme.emoji)
        assertNotNull(theme.colors)
        assertNotNull(theme.radii)
        assertNotNull(theme.navEmojis)
    }
}
