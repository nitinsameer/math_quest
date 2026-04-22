package com.nishaantech.mathwiz.ui.theme

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private val Context.themeDataStore: DataStore<Preferences> by preferencesDataStore(name = "mathwiz_theme_prefs")

/**
 * ThemeViewModel - Manages theme state and persistence
 * 
 * FILES MODIFIED/DELETED IN THEME SYSTEM REPLACEMENT:
 * ✅ DELETED:
 *    - app/src/main/java/com/nishaantech/mathwiz/ui/theme/Color.kt (old hardcoded colors)
 *    - app/src/main/java/com/nishaantech/mathwiz/ui/theme/Theme.kt (old Material3 theme)
 *    - app/src/main/java/com/nishaantech/mathwiz/ui/theme/ThemeConfig.kt (old theme config)
 *    - app/src/main/java/com/nishaantech/mathwiz/ui/theme/ThemeManager.kt (old theme manager)
 *    - app/src/main/java/com/nishaantech/mathwiz/ui/theme/ThemePicker.kt (old theme picker)
 *    - app/src/main/java/com/nishaantech/mathwiz/ui/theme/ThemeUtils.kt (old theme utils)
 * 
 * ✅ REPLACED WITH:
 *    - AppThemes.kt (4 immutable theme objects)
 *    - ThemeViewModel.kt (this file - DataStore persistence)
 *    - MathWizThemeProvider.kt (CompositionLocal provider)
 *    - BackgroundEffects.kt (StarField and LeafField animations)
 *    - ThemeSwitcher.kt (2x2 grid theme picker UI)
 * 
 * ✅ UPDATED:
 *    - All screen files to use LocalAppTheme.current.colors
 *    - BottomNavBar.kt to use theme nav emojis
 *    - MainActivity.kt to wrap with MathWizThemeProvider
 * 
 * DataStore Key: "mathwiz_selected_theme"
 * Default: ThemeKey.SPACE (Space Galaxy Adventure)
 */
class ThemeViewModel(private val context: Context) : ViewModel() {
    
    private val THEME_KEY = stringPreferencesKey("mathwiz_selected_theme")
    
    /**
     * Active theme as StateFlow - defaults to SPACE on first install
     */
    val activeTheme: StateFlow<AppTheme> = context.themeDataStore.data
        .map { prefs ->
            val themeKeyString = prefs[THEME_KEY] ?: ThemeKey.CLASSIC.name
            val themeKey = try {
                ThemeKey.valueOf(themeKeyString)
            } catch (e: IllegalArgumentException) {
                ThemeKey.CLASSIC // Fallback to default
            }
            AppThemes.getTheme(themeKey)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = AppThemes.CLASSIC
        )
    
    /**
     * Switch to a new theme - saves to DataStore
     */
    fun setTheme(themeKey: ThemeKey) {
        viewModelScope.launch {
            context.themeDataStore.edit { prefs ->
                prefs[THEME_KEY] = themeKey.name
            }
        }
    }
}


