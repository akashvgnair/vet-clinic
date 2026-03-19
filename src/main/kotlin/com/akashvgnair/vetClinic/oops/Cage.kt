package com.akashvgnair.vetClinic.oops

class Cage<T: Animal> {
    private var animal: T? = null

    fun isEmpty(): Boolean = animal == null

    fun place(animal: T) {
        if (!isEmpty()) {
            throw IllegalStateException("An animal is already in the cage")
        }
        this.animal = animal
    }

    fun remove(): T {
        if(isEmpty()) {
            throw IllegalStateException("Cage is empty")
        }

        val poppedAnimal = animal!!
        animal = null
        return poppedAnimal
    }

    fun peek(): T? = animal
}