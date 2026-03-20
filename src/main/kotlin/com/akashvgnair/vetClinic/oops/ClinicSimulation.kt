package com.akashvgnair.vetClinic.oops

class ClinicSimulation {
    fun run() {
        val clinic = VetClinic("My clinic", "APJ Street", EmergencyPricing)
        val clinicregistry = VetClinicRegistry.registerClinic(clinic)
        val vet = Veterinarian("John", "1", "Surgeon", Schedule())
        val receptionist = Receptionist("Ana", "2")
        val technician = Technician("David", "3")
        val owner = Owner("Katy", "Parry", "katy.parry@example.com", "34135-135")

        println("Creating animals")
        val dog = FactoryProvider.getFactory("dog").create("Tommy", "Doberman", 5, 4.65, owner.id)
        val cat = FactoryProvider.getFactory("cat").create("Lacy", "Persian", 3, 2.3, owner.id)
        val bird = FactoryProvider.getFactory("bird").create("Duff", "Flying bird", 1, 0.5, owner.id)

        println(dog)
        println(cat)
        println(bird)

        println("Adding listeners")
        clinic.addListener(DashboardUpdater)
        clinic.addListener(InventoryTracker)
        clinic.addListener(NotificationService)

        println("Updating the pricing strategy")
        clinic.pricingStrategy = LoyaltyPricing


        println("Adding a new appointment")
        val appointment = Appointment("Dog emergency", true, dog, vet, "2026-03-20", AppointmentType.EMERGENCY)
        println(appointment)

        clinic.bookAppointment(appointment)
        appointment.printSummary()
        val treatment = Treatment(
            "Treatment for the dog", "Treatment emergency", "High dose of pain killers",
            dosage = "High",
            cost = 13.23
        )

        clinic.calculateBill(appointment)
        handlePayment(PaymentResult.Success("qwerty"))
        clinic.pricingStrategy = EmergencyPricing

        appointment.printSummary()
        treatment.printSummary()
    }
}