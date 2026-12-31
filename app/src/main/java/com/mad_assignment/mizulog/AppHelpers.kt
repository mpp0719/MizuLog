package com.mad_assignment.mizulog

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.app.Activity
import android.content.Intent
import android.provider.Settings
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.DecelerateInterpolator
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

/** True when the user turned off animations in system Settings > Developer options. */
private fun View.animationsOff(): Boolean =
    Settings.Global.getFloat(
        context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f
    ) == 0f

/** Gentle endless up/down loop so water-themed images feel alive. No-op if animations are off. */
fun View.bob() {
    if (animationsOff()) return
    val lift = -6f * resources.displayMetrics.density
    ObjectAnimator.ofFloat(this, View.TRANSLATION_Y, 0f, lift).apply {
        duration = 1600
        repeatCount = ValueAnimator.INFINITE
        repeatMode = ValueAnimator.REVERSE
        interpolator = AccelerateDecelerateInterpolator()
        start()
    }
}

/** One-time fade + rise when a screen or card appears. Stays visible if animations are off. */
fun View.fadeUp(delayMs: Long = 0) {
    if (animationsOff()) return
    alpha = 0f
    translationY = 24f * resources.displayMetrics.density
    animate()
        .alpha(1f).translationY(0f)
        .setStartDelay(delayMs)
        .setDuration(450)
        .setInterpolator(DecelerateInterpolator())
        .start()
}

/** Pop-in for the Result screen's success drop. No-op if animations are off. */
fun View.popIn() {
    if (animationsOff()) return
    alpha = 0f
    scaleX = 0.8f
    scaleY = 0.8f
    animate()
        .alpha(1f).scaleX(1f).scaleY(1f)
        .setDuration(400)
        .setInterpolator(DecelerateInterpolator())
        .start()
}

/** Cup grows up from its base, like filling. No-op if animations are off. */
fun View.growUp(delayMs: Long = 0) {
    if (animationsOff()) return
    post {
        pivotY = height.toFloat()
        alpha = 0f
        scaleY = 0.7f
        animate()
            .alpha(1f).scaleY(1f)
            .setStartDelay(delayMs)
            .setDuration(600)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }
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
