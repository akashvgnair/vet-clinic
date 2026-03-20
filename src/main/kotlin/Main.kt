import com.akashvgnair.vetClinic.oops.Animal
import com.akashvgnair.vetClinic.oops.AnimalRepository
import com.akashvgnair.vetClinic.oops.Appointment
import com.akashvgnair.vetClinic.oops.AppointmentReminder
import com.akashvgnair.vetClinic.oops.AppointmentType
import com.akashvgnair.vetClinic.oops.Billable
import com.akashvgnair.vetClinic.oops.Bird
import com.akashvgnair.vetClinic.oops.Cage
import com.akashvgnair.vetClinic.oops.Cat
import com.akashvgnair.vetClinic.oops.DashboardUpdater
import com.akashvgnair.vetClinic.oops.Dog
import com.akashvgnair.vetClinic.oops.EmailSender
import com.akashvgnair.vetClinic.oops.EmergencyPricing
import com.akashvgnair.vetClinic.oops.FactoryProvider
import com.akashvgnair.vetClinic.oops.InventoryTracker
import com.akashvgnair.vetClinic.oops.MedicalHistory
import com.akashvgnair.vetClinic.oops.MedicalRecord
import com.akashvgnair.vetClinic.oops.Money
import com.akashvgnair.vetClinic.oops.NotificationService
import com.akashvgnair.vetClinic.oops.Owner
import com.akashvgnair.vetClinic.oops.PaymentResult
import com.akashvgnair.vetClinic.oops.Printable
import com.akashvgnair.vetClinic.oops.Receptionist
import com.akashvgnair.vetClinic.oops.Reptile
import com.akashvgnair.vetClinic.oops.SmsSender
import com.akashvgnair.vetClinic.oops.StaffMember
import com.akashvgnair.vetClinic.oops.StandardPricing
import com.akashvgnair.vetClinic.oops.Technician
import com.akashvgnair.vetClinic.oops.Treatment
import com.akashvgnair.vetClinic.oops.VetClinic
import com.akashvgnair.vetClinic.oops.VetClinicRegistry
import com.akashvgnair.vetClinic.oops.Veterinarian
import com.akashvgnair.vetClinic.oops.Weight
import com.akashvgnair.vetClinic.oops.handlePayment
import com.akashvgnair.vetClinic.oops.isElderly
import com.akashvgnair.vetClinic.oops.numberOfPets
import com.akashvgnair.vetClinic.oops.printAnimals
import com.akashvgnair.vetClinic.oops.toFixed
import com.akashvgnair.vetClinic.oops.toTitleCase
import com.akashvgnair.vetClinic.oops.totalCost
import com.akashvgnair.vetClinic.oops.totalRevenue
import java.math.BigDecimal
import java.util.Currency

fun main() {
    val owner = Owner("Mark", "Adams", "mark.adams@example.com", "+999abc_.3,949249nedge-=")
    val animal = Animal("Tommy", "Dog", "Labrador", 10, 15.5, owner.id)
    animal.addNote("Healthy")
    animal.addNote("Eating well")
    println(animal.getNotes())

    animal.updateWeight(16.89)
    println(animal.getWeightInKg())

    val wallet = owner.wallet
    wallet.deposit(1000.00)
    wallet.withdraw(500.00)
    println(wallet.getBalance())
    val clinicWithoutAddress = VetClinic("Best Clinic")
    val clinicWithAddress = VetClinic("My Clinic", "Downtown 0 street")
    val weight = Weight.fromGrams(2435)

    println(owner)
    println(clinicWithoutAddress)
    println(clinicWithAddress)
    println(weight)

    val dog = Dog("Tommy", "Doberman", 10, 10.23, false, owner.id)
    val cat = Cat("Ginger", "Persian", 3, 4.4, owner.id)
    dog.addNote("Good health")
    val animals: List<Animal> = listOf(
        dog,
        cat,
        Reptile("Jack", "Salt water", 45, 100.34, owner.id),
        Bird("Daisy", "Parrot", 3, 1.23, true, owner.id)
    )

    for (animal in animals) {
        println(animal.speak())
        println(animal.getNotes())
    }

    val vet = Veterinarian("John", "111", "Expert in day care of animals")
    println(vet.examine(dog))

    val staffs: List<StaffMember> = listOf(
        vet,
        Receptionist("Ana", "222"),
        Technician("Mike", "333")
    )

    for (staff in staffs) {
        println(staff.role())
    }

    val appointment1 = Appointment(
        description = "Appointment for dog",
        isScheduled = true,
        animal = dog,
        staff = vet,
        dateTime = "2025-12-14",
        appointmentType = AppointmentType.SURGERY
    )

    val treatment1 = Treatment(
        description = "Treatment for the dog",
        name = "Leg surgery",
        medication = "Pain medication for dogs",
        dosage = "Medium intensity dosage",
        cost = 100.21
    )

    val treatment2 = Treatment(
        description = "Treatment for the same dog",
        name = "Eye surgery",
        medication = "Eye gel for dogs",
        dosage = "Low intensity dosage",
        cost = 67.2
    )

    val billables: List<Billable> = listOf(
        appointment1, treatment1, treatment2
    )

    val printables: List<Printable> = listOf(dog, appointment1, treatment1, treatment2, owner)

    var totalCost = 0.0
    for (billable in billables) {
        totalCost += billable.calculateCost()
        println(billable.description)
    }
    println("Total cost of the billing is $totalCost")

    for (printable in printables) {
        printable.printSummary()
    }

    println("=================")
    val record1 = MedicalRecord(
        animal = dog,
        date = "2025-03-18",
        diagnosis = "foot medicine",
        treatment = treatment1
    )

    val (anim, date, diag, treat) = record1.copy(date = "2025-01-09")
    println("Animal $anim, date: $date, diagnosis: $diag, treatment: $treat")


    val successfulPayment = PaymentResult.Success("wdfe-wrgweg-qegqw-134")
    val insufficientFunds = PaymentResult.InsufficientFunds(30.0)
    val transactionDeclined = PaymentResult.Declined("User declined transaction")

    handlePayment(successfulPayment)
    handlePayment(insufficientFunds)
    handlePayment(transactionDeclined)


    VetClinicRegistry.registerClinic(
        VetClinic(
            name = "Clinic 1",
            address = "Address 1"
        )
    )

    VetClinicRegistry.registerClinic(
        VetClinic(
            name = "Clinic 2",
            address = "Address 2"
        )
    )

    VetClinicRegistry.registerClinic(
        VetClinic(
            name = "Clinic 3",
            address = "Address 3"
        )
    )

    val clinic: VetClinic? = VetClinicRegistry.findByName("Clinic 3")
    clinic?.let {
        println(clinic)
    }

    val clinicNotFound: VetClinic? = VetClinicRegistry.findByName("Clinic 4")
    println(clinicNotFound)

    val appointment2 = Appointment(
        description = "Appointment for dog",
        isScheduled = true,
        animal = dog,
        staff = vet,
        dateTime = "2025-12-15",
        appointmentType = AppointmentType.EMERGENCY
    )

    println(appointment1)
    println(appointment2)

    val cost = totalCost(billables).toFixed(2)
    println("Total cost for billable items: $cost")


    val ageComparator: Comparator<Animal> = Comparator { a, b -> a.age - b.age }

    val dogs: List<Dog> = listOf(
        Dog("Rex", "Labrador", 8, 30.0, true, owner.id),
        Dog("Puppy", "Beagle", 1, 5.0, false, null),
        Dog("Old Boy", "Poodle", 14, 12.0, true, null)
    )

    val sorted = dogs.sortedWith(ageComparator)
    printAnimals(sorted)

    println("===================")

    val dogCage: Cage<Dog> = Cage()
    println(dogCage.isEmpty())
    dogCage.place(dog)
    println(dogCage.isEmpty())
    println(dogCage.peek())
    dogCage.remove()
    println(dogCage.isEmpty())
    println(dogCage.peek())


    println("==============")
    val emailAppointmentReminder = AppointmentReminder(EmailSender)
    emailAppointmentReminder.send("Good morning", "Akash Venugopal")

    val smsAppointmentReminder = AppointmentReminder(SmsSender)
    smsAppointmentReminder.send("Good morning", "Akash Venugopal")

    val medicalHistory = MedicalHistory(dog)
    medicalHistory.printSummary()

    println(clinic?.expensiveReport)
    println(clinic?.expensiveReport)

    owner.address = "LA"
    owner.address = "New york"


    println("===============")

    val department = VetClinic.Department("vet department", vet)
    val shift = clinic?.Shift(vet, 1, 13)

    println(department)
    println(shift)

    println(owner.numberOfPets())
    println(dog.isElderly())

    val appointments: List<Appointment> = listOf(appointment1, appointment2)
    println(appointments.totalRevenue())

    println(department.name.toTitleCase())

    val money1 = Money(BigDecimal.valueOf(20L), Currency.getInstance("EUR"))
    val money2 = Money(BigDecimal.valueOf(10L), Currency.getInstance("EUR"))
    val money3 = Money(BigDecimal.valueOf(10L), Currency.getInstance("USD"))

    println(money1 + money2)
    println(money1 - money2)
    println(money1 * 10)
    println(money1 > money2)

    try {
        money1 + money3
    } catch (e: IllegalArgumentException) {
        println(e.message)
    }


    println("==================")
    println(clinic?.calculateBill(appointment1))
    clinic?.pricingStrategy = EmergencyPricing
    println(clinic?.calculateBill(appointment1))

    clinic?.bookAppointment(appointment1)
    clinic?.addListener(DashboardUpdater)
    clinic?.bookAppointment(appointment1)
    clinic?.addListener(NotificationService)
    clinic?.addListener(InventoryTracker)
    clinic?.bookAppointment(appointment1)
    clinic?.removeListener(NotificationService)
    clinic?.bookAppointment(appointment1)


    val tuffyDog = FactoryProvider.getFactory("dog").create("Tuffy", "bulldog", 12, 10.2, null)
    println(tuffyDog.species)
}