package com.akashvgnair.vetClinic.oops

class Owner(val firstName: String, val lastName: String, val email: String, phone: String) {
     class Wallet(private var balance: Double) {
        fun deposit(money: Double) {
            if(money <= 0) throw IllegalArgumentException("Money should be positive")
            balance += money
        }

        fun withdraw(money: Double) {
            if(money > balance) throw IllegalArgumentException("Withdrawal cannot be more than balance")
            balance -= money
        }

        fun getBalance(): Double = balance
    }
    val fullName: String
        get() =  "$firstName $lastName"

    var phone = phone.filter { it.isDigit() }
        set(value) {
            field = value.filter { it.isDigit() }
        }

    internal val wallet = Wallet(0.0)
    override fun toString(): String {
        return "Owner(fullName='$fullName', email='$email', phone='$phone')"
    }
}