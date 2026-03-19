package com.akashvgnair.vetClinic.oops

interface Schedulable {
    var isScheduled: Boolean
    fun cancel() {
        isScheduled = false
    }
    fun schedule(dateTime: String)
}