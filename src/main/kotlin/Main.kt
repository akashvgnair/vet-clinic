import com.akashvgnair.vetClinic.oops.Animal
import com.akashvgnair.vetClinic.oops.Owner
import com.akashvgnair.vetClinic.oops.VetClinic
import com.akashvgnair.vetClinic.oops.Weight

fun main() {
    val animal = Animal("Tommy", "Dog", "Labrador", 10, 15.5)
    animal.addNote("Healthy")
    animal.addNote("Eating well")
    println(animal.getNotes())

    animal.updateWeight(16.89)
    println(animal.getWeightInKg())

    val owner = Owner("Mark", "Adams", "mark.adams@example.com", "+999abc_.3,949249nedge-=")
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

}