package com.akashvgnair.vetClinic.oops

import java.util.UUID

open class Animal(val name: String, val species: String, val breed: String, val age: Int, private var weight: Double) :
    Printable {
    init {
        println(toString())
    }

    val id: String = UUID.randomUUID().toString()

    private val medicalNotes: MutableList<String> = mutableListOf()

    fun addNote(note: String) {
        medicalNotes.add(note)
    }


    fun getNotes(): List<String> = medicalNotes.toList()

    fun getWeightInKg(): Double = weight
    fun updateWeight(newWeight: Double) {
        if (newWeight <= 0) throw IllegalArgumentException("Weight should be positive")
        weight = newWeight
    }

    override fun toString(): String {
        return "Animal(name='$name', species='$species', breed='$breed', age=$age, weight=$weight)"
    }

    open fun speak(): String = "..."
    override fun printSummary() {
        println(toString())
    }
}

class Dog(
    name: String,
    breed: String,
    age: Int,
    weight: Double,
    vaccinated: Boolean,
) : Animal(name, "Dog", breed, age, weight) {

    private var isVaccinated: Boolean = vaccinated

    fun getIsVaccinated(): Boolean = isVaccinated
    fun putVaccination() {
        if (isVaccinated) throw IllegalArgumentException("Dog already vaccinated")
        isVaccinated = true
    }

    override fun speak(): String = "Bow Bow"
}

class Bird(
    name: String,
    breed: String,
    age: Int,
    weight: Double,
    val canFly: Boolean,
) : Animal(name, "Bird", breed, age, weight) {
    override fun speak(): String = "Chirp chirp"
}

class Cat(
    name: String,
    breed: String,
    age: Int,
    weight: Double,
) : Animal(name, "Cat", breed, age, weight) {
    override fun speak(): String = "Meow meow"
}

class Reptile(
    name: String,
    breed: String,
    age: Int,
    weight: Double,
) : Animal(name, "Crocodile", breed, age, weight) {
    override fun speak(): String = "Arghhhh!"
}

fun printAnimals(animals: List<out Animal>) {
    for (animal in animals) {
        animal.printSummary()
    }
}

