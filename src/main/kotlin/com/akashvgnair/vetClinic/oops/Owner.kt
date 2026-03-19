package com.akashvgnair.vetClinic.oops

import java.util.UUID
import kotlin.properties.Delegates

typealias OwnerId = String

class Owner(val firstName: String, val lastName: String, val email: String, phone: String) : Printable {
    class Wallet(private var balance: Double) {
        fun deposit(money: Double) {
            if (money <= 0) throw IllegalArgumentException("Money should be positive")
            balance += money
        }

        fun withdraw(money: Double) {
            if (money > balance) throw IllegalArgumentException("Withdrawal cannot be more than balance")
            balance -= money
        }

        fun getBalance(): Double = balance
    }

    val id: OwnerId = UUID.randomUUID().toString()
    val fullName: String
        get() = "$firstName $lastName"

    var phone = phone.filter { it.isDigit() }
        set(value) {
            field = value.filter { it.isDigit() }
        }

    var address: String by Delegates.observable("Unset") {
        _, oldValue, newValue ->
        println("Address changed from old Address: $oldValue to New Address: $newValue")
    }

    override fun printSummary() {
        println(toString())
    }

    init {
        OwnerRepository.save(this)
    }

    internal val wallet = Wallet(0.0)
    override fun toString(): String {
        return "Owner(firstName='$firstName', lastName='$lastName', email='$email', fullName='$fullName', phone='$phone', wallet=$wallet)"
    }
}

fun Owner.numberOfPets(): Int = AnimalRepository.findAllByOwnerId(this.id).size
