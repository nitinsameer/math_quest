package com.nishaantech.mathwiz

import android.app.Application
import com.nishaantech.mathwiz.data.PlayerRepository

class MathWizApp : Application() {
    val playerRepository: PlayerRepository by lazy { PlayerRepository(this) }
}
