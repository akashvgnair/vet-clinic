package com.akashvgnair.vetClinic.oops

enum class AppointmentType(val baseCost: Double) {
    CHECKUP(50.0), VACCINATION(75.0), SURGERY(250.0), DENTAL(120.0), EMERGENCY(300.0)
}