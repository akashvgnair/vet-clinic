package com.akashvgnair.vetClinic.oops

interface Repository<T> {

    fun save(item: T)
    fun findById(id: String): T?
    fun findAll(): List<T>
    fun delete(id: String): Boolean
}

object AnimalRepository: Repository<Animal> {
    private val animals: MutableMap<String, Animal> = mutableMapOf()
    
    override fun save(item: Animal) {
        animals[item.id] = item
    }

    override fun findById(id: String): Animal? {
        return animals[id]
    }

    override fun findAll(): List<Animal> {
       return animals.values.toList()
    }

    fun findAllByOwnerId(ownerId: OwnerId): List<Animal> {
        return findAll().filter { it.ownerId ==  ownerId}
    }

    override fun delete(id: String): Boolean {
        return animals.remove(id) != null
    }
}

object OwnerRepository: Repository<Owner> {
    private val owners: MutableMap<String, Owner> = mutableMapOf()

    override fun save(item: Owner) {
        owners[item.id] = item
    }

    override fun findById(id: String): Owner? {
        return owners[id]
    }

    override fun findAll(): List<Owner> {
        return owners.values.toList()
    }

    override fun delete(id: String): Boolean {
        return owners.remove(id) != null
    }
}

object AppointmentRepository: Repository<Appointment> {
    private val appointments: MutableMap<String, Appointment> = mutableMapOf()

    override fun save(item: Appointment) {
        appointments[item.id.toString()] = item
    }

    override fun findById(id: String): Appointment? {
        return appointments[id]
    }

    override fun findAll(): List<Appointment> {
        return appointments.values.toList()
    }

    override fun delete(id: String): Boolean {
        return appointments.remove(id) != null
    }
}