package com.akashvgnair.vetClinic.oops

class Treatment(override val description: String, val name: String, val medication: String, val dosage: String, var cost: Double) : Billable,
    Printable {
    override fun calculateCost(): Double {
        return cost
    }

    override fun printSummary() {
        println(toString())
    }

    override fun toString(): String {
        return "Treatment(description='$description', name='$name', medication='$medication', dosage='$dosage', cost=$cost)"
    }

}