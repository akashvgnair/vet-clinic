package com.akashvgnair.vetClinic.oops

import com.akashvgnair.vetClinic.oops.AppointmentType.*
import java.util.Locale
import java.util.Locale.getDefault

class Appointment(
    override val description: String,
    override var isScheduled: Boolean,
    val animal: Animal,
    val staff: Veterinarian,
    var dateTime: String,
    val appointmentType: AppointmentType
) : Billable, Schedulable, Printable {
    override fun calculateCost(): Double = appointmentType.baseCost

    val id = nextId()

    override fun schedule(dateTime: String) {
        this.dateTime = dateTime
    }

    override fun printSummary() {
        println(toString())
    }

    override fun toString(): String {
        return "Appointment(id=$id, description='$description', isScheduled=$isScheduled, animal=$animal, staff=$staff, dateTime='$dateTime', appointmentType=$appointmentType)"
    }

    companion object {
        private var counter = 0
        fun nextId(): Int {
            counter += 1
            return counter
        }
    }

    init {
        AppointmentRepository.save(this)
    }
}

fun List<Appointment>.totalRevenue(): Double {
    return this.sumOf { it.calculateCost() }
}

fun String.toTitleCase(): String {
    return this.split(" ").joinToString(" ") { word -> word.replaceFirstChar { it.titlecase() } }
}