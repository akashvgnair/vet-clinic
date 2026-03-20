package com.akashvgnair.vetClinic.oops

class VetClinic(val name: String, val address: String, var pricingStrategy: PricingStrategy = StandardPricing) {
    constructor(name: String, pricingStrategy: PricingStrategy = StandardPricing) : this(
        name,
        address = "Unknown",
        pricingStrategy
    )

    private val observers: MutableList<ClinicEventListener> = mutableListOf()
    override fun toString(): String {
        return "VetClinic(name='$name', address='$address')"
    }

    val expensiveReport by lazy {
        println("Computing report...")
        "Clinic: $name, Address: $address — Full report generated"
    }

    fun calculateBill(appointment: Appointment): Double {
        return pricingStrategy.calculate(appointment.appointmentType.baseCost)
    }

    data class Department(val name: String, val head: StaffMember)

    inner class Shift(val staffMember: StaffMember, val startHour: Int, val endHour: Int) {
        override fun toString(): String {
            return "Shift(staffMember=$staffMember, startHour=$startHour, endHour=$endHour)"
        }
    }

    fun addListener(listener: ClinicEventListener) {
        observers.add(listener)
    }

    fun removeListener(listener: ClinicEventListener) {
        observers.remove(listener)
    }

    fun bookAppointment(appointment: Appointment) {
        observers.forEach {
            it.onAppointmentBooked(appointment)
        }
    }

    fun receivePayment(amount: Double) {
        observers.forEach {
            it.onPaymentReceived(amount)
        }
    }

}

// Give VetClinic a list of listeners, methods addListener(listener: ClinicEventListener) and removeListener(listener: ClinicEventListener),
// and have it notify all listeners when an appointment is booked or a payment is received.