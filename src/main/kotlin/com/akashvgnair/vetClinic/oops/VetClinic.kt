package com.akashvgnair.vetClinic.oops

class VetClinic(val name: String, val address: String) {
    constructor(name: String): this(name, address = "Unknown")

    override fun toString(): String {
        return "VetClinic(name='$name', address='$address')"
    }

    val expensiveReport by lazy {
        println("Computing report...")
        "Clinic: $name, Address: $address — Full report generated"
    }

    data class Department(val name: String, val head: StaffMember)

    inner class Shift(val staffMember: StaffMember, val startHour: Int, val endHour: Int) {
        override fun toString(): String {
            return "Shift(staffMember=$staffMember, startHour=$startHour, endHour=$endHour)"
        }
    }
}