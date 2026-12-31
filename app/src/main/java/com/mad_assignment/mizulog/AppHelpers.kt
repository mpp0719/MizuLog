package com.mad_assignment.mizulog

import android.app.Activity
import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

/** Names of the values passed between activities with Intent. */
object IntentKeys {
    const val NAME = "name"
    const val AGE = "age"
    const val WEIGHT = "weight"
    const val ACTIVITY_LEVEL = "activity_level"
    const val WATER_ML = "water_ml"
}

fun Activity.showToast(messageId: Int) {
    Toast.makeText(this, messageId, Toast.LENGTH_SHORT).show()
}

/** Closes all screens, which clears the user's details, and reopens the splash screen. */
fun Activity.logout() {
    val splash = Intent(this, SplashActivity::class.java)
    splash.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
    startActivity(splash)
}

/**
 * Lets the app draw behind the status and navigation bars, as Android 15 and later require,
 * while keeping [content] clear of those bars and of the keyboard.
 */
fun AppCompatActivity.setUpEdgeToEdge(content: View, hasAppBar: Boolean) {
    enableEdgeToEdge()

    if (hasAppBar) {
        // The app bar is dark in both modes, so its status bar icons must be light.
        WindowCompat.getInsetsController(window, window.decorView)
            .isAppearanceLightStatusBars = false
    }

    ViewCompat.setOnApplyWindowInsetsListener(content) { view, insets ->
        val bars = insets.getInsets(
            WindowInsetsCompat.Type.systemBars() or
                WindowInsetsCompat.Type.displayCutout() or
                WindowInsetsCompat.Type.ime()
        )
        // The app bar already leaves room for the status bar at the top.
        val top = if (hasAppBar) 0 else bars.top
        view.setPadding(bars.left, top, bars.right, bars.bottom)
        insets
    }
}
