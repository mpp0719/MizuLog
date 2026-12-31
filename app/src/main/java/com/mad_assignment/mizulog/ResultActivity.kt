package com.mad_assignment.mizulog

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class ResultActivity : AppCompatActivity() {

    // Declare Views
    private lateinit var tvName: TextView
    private lateinit var tvAge: TextView
    private lateinit var tvWeight: TextView
    private lateinit var tvActivity: TextView
    private lateinit var tvWaterMl: TextView
    private lateinit var tvWaterLitres: TextView
    private lateinit var tvActivityAdditional: TextView
    private lateinit var tvTipAmount: TextView
    private lateinit var tvTipActivity: TextView
    private lateinit var btnBack: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)
        setUpEdgeToEdge(findViewById(R.id.main), hasAppBar = true)

        // Initialize Views
        tvName = findViewById(R.id.tvName)
        tvAge = findViewById(R.id.tvAge)
        tvWeight = findViewById(R.id.tvWeight)
        tvActivity = findViewById(R.id.tvActivity)
        tvWaterMl = findViewById(R.id.tvWaterMl)
        tvWaterLitres = findViewById(R.id.tvWaterLitres)
        tvActivityAdditional = findViewById(R.id.tvActivityAdditional)
        tvTipAmount = findViewById(R.id.tvTipAmount)
        tvTipActivity = findViewById(R.id.tvTipActivity)
        btnBack = findViewById(R.id.btnBack)
        btnLogout = findViewById(R.id.btnLogout)

        showResult()

        findViewById<View>(R.id.ivDropCheck).popIn()
        findViewById<View>(R.id.cardSummary).fadeUp()
        findViewById<View>(R.id.cardResult).fadeUp(120)
        findViewById<View>(R.id.cardActivityAdditional).fadeUp(240)
        findViewById<View>(R.id.cardTip).fadeUp(360)
        findViewById<View>(R.id.ivGlass).growUp(300)

        btnBack.setOnClickListener {
            finish()
        }
        btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun showResult() {
        // 1. Read the values sent by CalculateActivity
        val name = intent.getStringExtra(IntentKeys.NAME)
        val age = intent.getIntExtra(IntentKeys.AGE, 0)
        val weight = intent.getDoubleExtra(IntentKeys.WEIGHT, 0.0)
        val levelName = intent.getStringExtra(IntentKeys.ACTIVITY_LEVEL)
            ?: ActivityLevel.LOW.name
        val level = ActivityLevel.valueOf(levelName)
        val waterMl = intent.getDoubleExtra(IntentKeys.WATER_ML, 0.0)
        val waterLitres = WaterCalculator.mlToLitres(waterMl)

        // 2. Show the user's details. DecimalFormat shows 68.0 as "68"
        val weightText = DecimalFormat("0.##").format(weight)
        tvName.text = name
        tvAge.text = resources.getQuantityString(R.plurals.age_value, age, age)
        tvWeight.text = getString(R.string.weight_value, weightText)
        tvActivity.setText(level.label)

        // 3. Show the water intake and the hydration tips
        tvWaterMl.text = getString(R.string.water_ml, waterMl)
        tvWaterLitres.text = getString(R.string.water_litres, waterLitres)
        tvActivityAdditional.setText(level.additional)
        tvTipAmount.text = getString(R.string.tip_amount, waterLitres)
        tvTipActivity.setText(level.tip)
    }
}
