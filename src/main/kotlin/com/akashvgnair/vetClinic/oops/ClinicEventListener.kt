package com.akashvgnair.vetClinic.oops

interface ClinicEventListener {
    fun onAppointmentBooked(appointment: Appointment)
    fun onPaymentReceived(amount: Double)
}

object DashboardUpdater: ClinicEventListener {
    override fun onAppointmentBooked(appointment: Appointment) {
        println("Hey Dashboard, Appointment booked.")
    }

    override fun onPaymentReceived(amount: Double) {
        println("Hey Dashboard, Payment received")
    }
}

object InventoryTracker: ClinicEventListener {
    override fun onAppointmentBooked(appointment: Appointment) {
        println("Hey Inventory, Appointment booked.")
    }

    override fun onPaymentReceived(amount: Double) {
        println("Hey Inventory, Payment received")
    }
}

object NotificationService: ClinicEventListener {
    override fun onAppointmentBooked(appointment: Appointment) {
        println("Hey Notification, Appointment booked.")
    }

    override fun onPaymentReceived(amount: Double) {
        println("Hey Notification, Payment received")
    }
}