package com.akashvgnair.vetClinic.oops

class VetClinic(val name: String, val address: String) {
    constructor(name: String): this(name, address = "Unknown")

    override fun toString(): String {
        return "VetClinic(name='$name', address='$address')"
    }
}