package com.akashvgnair.vetClinic.oops

interface Billable {
    val description: String
    fun calculateCost(): Double
}

fun <T: Billable>totalCost(items: List<T>): Double = items.sumOf { it.calculateCost() }
