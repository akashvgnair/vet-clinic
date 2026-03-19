package com.akashvgnair.vetClinic.oops

object VetClinicRegistry {
    private val registeredClinics: MutableList<VetClinic> = mutableListOf()

    fun registerClinic(clinic: VetClinic) {
        registeredClinics.add(clinic)
    }

    fun findByName(name: String): VetClinic? {
        return registeredClinics.find { it.name == name }
    }

    fun getAll(): List<VetClinic> {
        return registeredClinics.toList()
    }
}