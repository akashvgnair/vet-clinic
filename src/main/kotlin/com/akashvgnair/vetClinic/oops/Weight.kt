package com.akashvgnair.vetClinic.oops

import java.math.BigDecimal
import java.math.RoundingMode

class Weight private constructor(private val weight: Double) {
    private val precision = 2
    val value: Double
        get() {
            return weight.toFixed(precision)
        }

    companion object {
        private const val GRAM_KG_UNIT = 1000.00
        fun fromGrams(grams: Int): Weight = Weight(grams / GRAM_KG_UNIT)
    }

    override fun toString(): String {
        return "Weight(value=$value)"
    }
}

fun Double.toFixed(precision: Int = 0): Double {
    return BigDecimal.valueOf(this).setScale(precision, RoundingMode.HALF_UP).toDouble()
}