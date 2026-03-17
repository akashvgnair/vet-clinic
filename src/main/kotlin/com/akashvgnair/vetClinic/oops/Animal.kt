package com.akashvgnair.vetClinic.oops

class Animal(val name: String, val species: String, val breed: String, val age: Int, val weight: Double) {
    init {
        println(toString())
    }

    override fun toString(): String {
        return "Animal(name='$name', species='$species', breed='$breed', age=$age, weight=$weight)"
    }
}