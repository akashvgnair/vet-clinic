import com.akashvgnair.vetClinic.oops.Animal
import com.akashvgnair.vetClinic.oops.Bird
import com.akashvgnair.vetClinic.oops.Cat
import com.akashvgnair.vetClinic.oops.Dog
import com.akashvgnair.vetClinic.oops.Owner
import com.akashvgnair.vetClinic.oops.Receptionist
import com.akashvgnair.vetClinic.oops.Reptile
import com.akashvgnair.vetClinic.oops.StaffMember
import com.akashvgnair.vetClinic.oops.Technician
import com.akashvgnair.vetClinic.oops.VetClinic
import com.akashvgnair.vetClinic.oops.Veterinarian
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

    val dog = Dog("Tommy", "Doberman", 10, 10.23, false)
    dog.addNote("Good health")
    val animals: List<Animal> = listOf(
        dog,
        Cat("Ginger", "Persian", 3, 4.4),
        Reptile("Jack", "Salt water", 45, 100.34),
        Bird("Daisy", "Parrot", 3, 1.23, true)
    )

    for (animal in animals ) {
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

    for(staff in staffs) {
        println(staff.role())
    }
}