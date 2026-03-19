package com.akashvgnair.vetClinic.oops

interface Schedulable {
    var isScheduled: Boolean
    fun cancel() {
        isScheduled = false
    }
    fun schedule(dateTime: String)
}

class Schedule() : Schedulable {
    override var isScheduled: Boolean = false
    var dateTime: String = ""

    override fun schedule(dateTime: String) {
        println("Scheduling...")
        isScheduled = true
        this.dateTime = dateTime
    }

    override fun cancel() {
        super.cancel()
    }
}