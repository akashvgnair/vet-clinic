package com.akashvgnair.vetClinic.oops

class Owner(firstName: String, lastName: String, val email: String) {
    val fullName: String = "$firstName $lastName"

    var phone: String = ""
        set(value) {
            field = value.replace("\\D".toRegex(), "")
        }

    override fun toString(): String {
        return "Owner(fullName='$fullName', email='$email', phone='$phone')"
    }
}