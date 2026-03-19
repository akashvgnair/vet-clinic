package com.akashvgnair.vetClinic.oops

abstract class StaffMember(val name: String, val employeeId: String) {
    abstract fun role(): String
}

class Veterinarian(name: String, employeeId: String, val specialization: String, val schedule: Schedule = Schedule()) : StaffMember(name, employeeId), Schedulable by schedule {
    override fun role(): String = "Treatment of animals"

    fun examine(animal: Animal): String = "Dr. $name examining ${animal.name} (${animal.species}), specialization: $specialization : $animal"
}

class Receptionist(name: String, employeeId: String) : StaffMember(name, employeeId) {
    override fun role(): String = "Help at the counter"
}

class Technician(name: String, employeeId: String) : StaffMember(name, employeeId) {
    override fun role(): String = "Technical help"
}