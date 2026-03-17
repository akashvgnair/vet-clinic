package com.akashvgnair.vetClinic

import com.akashvgnair.vetClinic.oops.Animal
import com.akashvgnair.vetClinic.oops.Owner
import com.akashvgnair.vetClinic.oops.VetClinic
import com.akashvgnair.vetClinic.oops.Weight

fun main() {
    Animal("Tommy", "Dog", "Labrador", 10, 15.5)
    val owner = Owner("Mark", "Adams", "mark.adams@example.com")
    owner.phone = "+999abc_.3,949249nedge-="
    val clinicWithoutAddress = VetClinic("Best Clinic")
    val clinicWithAddress = VetClinic("My Clinic", "Downtown 0 street")
    val weight = Weight.fromGrams(2435)


    println(owner)
    println(clinicWithoutAddress)
    println(clinicWithAddress)
    println(weight)

}