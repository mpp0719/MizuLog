package com.mad_assignment.mizulog

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class PersonalInfoActivity : AppCompatActivity() {

    // Declare Views
    private lateinit var etName: EditText
    private lateinit var etAge: EditText
    private lateinit var btnStart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personal_info)
        setUpEdgeToEdge(findViewById(R.id.main), hasAppBar = true)

        // Initialize Views
        etName = findViewById(R.id.etName)
        etAge = findViewById(R.id.etAge)
        btnStart = findViewById(R.id.btnStart)

        findViewById<View>(R.id.content).fadeUp()
        findViewById<View>(R.id.ivBottle).bob()

        btnStart.setOnClickListener {
            checkAndContinue()
        }
    }

    private fun checkAndContinue() {
        val name = etName.text.toString().trim()
        val ageText = etAge.text.toString().trim()
        val age = ageText.toIntOrNull()

        // Show a Toast if a value is missing or invalid
        when {
            name.isEmpty() -> showToast(R.string.error_name_empty)
            ageText.isEmpty() -> showToast(R.string.error_age_empty)
            age == null || age !in 1..120 -> showToast(R.string.error_age_invalid)
            else -> openCalculateScreen(name, age)
        }
    }

    private fun openCalculateScreen(name: String, age: Int) {
        // Pass the name and age to the next screen
        val next = Intent(this, CalculateActivity::class.java)
        next.putExtra(IntentKeys.NAME, name)
        next.putExtra(IntentKeys.AGE, age)
        startActivity(next)
    }
}
