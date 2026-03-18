package com.akashvgnair.vetClinic.oops

class Owner(val firstName: String, val lastName: String, val email: String, phone: String) {
    val fullName: String
        get() =  "$firstName $lastName"

    var phone = phone.filter { it.isDigit() }
        set(value) {
            field = value.filter { it.isDigit() }
        }

    override fun toString(): String {
        return "Owner(fullName='$fullName', email='$email', phone='$phone')"
    }
}