package com.akashvgnair.vetClinic.oops

class Animal(val name: String, val species: String, val breed: String, val age: Int, private var weight: Double) {
    init {
        println(toString())
    }

    private val medicalNotes: MutableList<String> = mutableListOf()

    fun addNote(note: String) {
        medicalNotes.add(note)
    }

    fun getNotes(): List<String> = medicalNotes.toList()

    fun getWeightInKg(): Double = weight
    fun updateWeight(newWeight: Double) {
        if(newWeight <= 0) throw IllegalArgumentException("Weight should be positive")
        weight = newWeight
    }

    override fun toString(): String {
        return "Animal(name='$name', species='$species', breed='$breed', age=$age, weight=$weight)"
    }
}