package com.akashvgnair.vetClinic.oops

abstract class AnimalFactory {
    abstract fun create(name: String, breed: String, age: Int, weight: Double, ownerId: OwnerId?): Animal
}


class DogFactory(var isVaccinated: Boolean) : AnimalFactory() {
    override fun create(
        name: String,
        breed: String,
        age: Int,
        weight: Double,
        ownerId: OwnerId?
    ): Dog {
        return Dog(name, breed, age, weight, isVaccinated, ownerId)
    }
}

class CatFactory: AnimalFactory() {
    override fun create(
        name: String,
        breed: String,
        age: Int,
        weight: Double,
        ownerId: OwnerId?
    ): Cat {
        return Cat(name, breed, age, weight, ownerId)
    }
}

class BirdFactory(var canFly: Boolean): AnimalFactory() {
    override fun create(
        name: String,
        breed: String,
        age: Int,
        weight: Double,
        ownerId: OwnerId?
    ): Bird {
        return Bird(name, breed, age, weight, canFly, ownerId)
    }
}

object FactoryProvider {
    fun getFactory(species: String): AnimalFactory {
        return when(species) {
            "dog" -> DogFactory(isVaccinated = false)
            "cat" -> CatFactory()
            "bird" -> BirdFactory(canFly = true)
            else -> {
                throw IllegalArgumentException("Pass dog, cat or bird")
            }
        }
    }
}