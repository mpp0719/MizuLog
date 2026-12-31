package com.mad_assignment.mizulog

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class CalculateActivity : AppCompatActivity() {

    // Declare Views
    private lateinit var toolbar: MaterialToolbar
    private lateinit var etWeight: EditText
    private lateinit var rgActivity: RadioGroup
    private lateinit var btnCalculate: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculate)
        setUpEdgeToEdge(findViewById(R.id.main), hasAppBar = true)

        // Initialize Views
        toolbar = findViewById(R.id.toolbar)
        etWeight = findViewById(R.id.etWeight)
        rgActivity = findViewById(R.id.rgActivity)
        btnCalculate = findViewById(R.id.btnCalculate)
        btnLogout = findViewById(R.id.btnLogout)

        findViewById<View>(R.id.content).fadeUp()
        findViewById<View>(R.id.ivDrop).bob()

        toolbar.setNavigationOnClickListener {
            finish()
        }
        btnCalculate.setOnClickListener {
            checkAndCalculate()
        }
        btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun checkAndCalculate() {
        val weightText = etWeight.text.toString().trim()
        val weight = weightText.toDoubleOrNull()
        val level = selectedLevel()

        // Show a Toast if a value is missing or invalid
        when {
            weightText.isEmpty() -> showToast(R.string.error_weight_empty)
            weight == null || weight !in 1.0..500.0 ->
                showToast(R.string.error_weight_invalid)
            level == null -> showToast(R.string.error_level_empty)
            else -> openResultScreen(weight, level)
        }
    }

    /** Returns null when the user has not chosen an activity level yet. */
    private fun selectedLevel(): ActivityLevel? {
        return when (rgActivity.checkedRadioButtonId) {
            R.id.rbLow -> ActivityLevel.LOW
            R.id.rbModerate -> ActivityLevel.MODERATE
            R.id.rbHigh -> ActivityLevel.HIGH
            else -> null
        }
    }

    private fun openResultScreen(weight: Double, level: ActivityLevel) {
        // Pass on the name and age, and add the values from this screen
        val next = Intent(this, ResultActivity::class.java)
        next.putExtra(IntentKeys.NAME, intent.getStringExtra(IntentKeys.NAME))
        next.putExtra(IntentKeys.AGE, intent.getIntExtra(IntentKeys.AGE, 0))
        next.putExtra(IntentKeys.WEIGHT, weight)
        next.putExtra(IntentKeys.ACTIVITY_LEVEL, level.name)
        next.putExtra(IntentKeys.WATER_ML, WaterCalculator.intakeInMl(weight))
        startActivity(next)
    }
}
