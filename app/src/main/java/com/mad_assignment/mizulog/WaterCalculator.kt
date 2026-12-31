package com.mad_assignment.mizulog

/** The assignment's formula: daily water intake (ml) = weight (kg) x 35. */
object WaterCalculator {

    private const val ML_PER_KG = 35

    fun intakeInMl(weightKg: Double): Double = weightKg * ML_PER_KG

    fun mlToLitres(ml: Double): Double = ml / 1000
}

/** The activity levels to choose from, each with its own tip and extra water range. */
enum class ActivityLevel(val label: Int, val tip: Int, val additional: Int) {
    LOW(R.string.level_low, R.string.tip_low, R.string.additional_low),
    MODERATE(R.string.level_moderate, R.string.tip_moderate, R.string.additional_moderate),
    HIGH(R.string.level_high, R.string.tip_high, R.string.additional_high)
}
