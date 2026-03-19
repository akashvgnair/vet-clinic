package com.akashvgnair.vetClinic.oops

class WaitingRoom {
    private val queue: Queue<Appointment> = Queue()

    fun addAppointment(appointment: Appointment) {
        queue.enqueue(appointment)
    }

    fun nextAppointment(): Appointment? = queue.dequeue()



}