package com.nishaantech.mathwiz.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class EncryptedDataStoreManagerTest {

    private lateinit var manager: EncryptedDataStoreManager
    private lateinit var context: Context

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        manager = EncryptedDataStoreManager(context)
    }

    @Test
    fun `saveString and getString should work correctly`() = runTest {
        // Given
        val key = "test_key"
        val value = "test_value"

        // When
        manager.saveString(key, value)
        val retrieved = manager.getString(key, "default")

        // Then
        assertEquals(value, retrieved)
    }

    @Test
    fun `saveBoolean and getBoolean should work correctly`() = runTest {
        // Given
        val key = "test_bool"

        // When
        manager.saveBoolean(key, true)
        val retrieved = manager.getBoolean(key, false)

        // Then
        assertTrue(retrieved)
    }

    @Test
    fun `saveInt and getInt should work correctly`() = runTest {
        // Given
        val key = "test_int"
        val value = 42

        // When
        manager.saveInt(key, value)
        val retrieved = manager.getInt(key, 0)

        // Then
        assertEquals(value, retrieved)
    }

    @Test
    fun `saveLong and getLong should work correctly`() = runTest {
        // Given
        val key = "test_long"
        val value = 123456789L

        // When
        manager.saveLong(key, value)
        val retrieved = manager.getLong(key, 0L)

        // Then
        assertEquals(value, retrieved)
    }

    @Test
    fun `getString should return default when key not found`() = runTest {
        // When
        val retrieved = manager.getString("nonexistent_key", "default_value")

        // Then
        assertEquals("default_value", retrieved)
    }

    @Test
    fun `getBoolean should return default when key not found`() = runTest {
        // When
        val retrieved = manager.getBoolean("nonexistent_key", true)

        // Then
        assertTrue(retrieved)
    }

    @Test
    fun `clearAll should remove all data`() = runTest {
        // Given
        manager.saveString("key1", "value1")
        manager.saveBoolean("key2", true)
        manager.saveInt("key3", 100)

        // When
        manager.clearAll()

        // Then
        assertEquals("default", manager.getString("key1", "default"))
        assertFalse(manager.getBoolean("key2", false))
        assertEquals(0, manager.getInt("key3", 0))
    }

    @Test
    fun `data should persist across manager instances`() = runTest {
        // Given
        val key = "persist_test"
        val value = "persistent_value"
        manager.saveString(key, value)

        // When - Create new manager instance
        val newManager = EncryptedDataStoreManager(context)
        val retrieved = newManager.getString(key, "default")

        // Then
        assertEquals(value, retrieved)
    }

    @Test
    fun `overwriting value should work correctly`() = runTest {
        // Given
        val key = "overwrite_test"
        manager.saveString(key, "old_value")

        // When
        manager.saveString(key, "new_value")
        val retrieved = manager.getString(key, "default")

        // Then
        assertEquals("new_value", retrieved)
    }
}
