package com.akashvgnair.vetClinic.oops

//Create an interface NotificationSender with send(message: String, recipient: String).
//Implement EmailSender (prints "Email to [recipient]: [message]") and SmsSender (prints "SMS to [recipient]: [message]").

interface NotificationSender {
    fun send(message: String, recipient: String)
}


object EmailSender: NotificationSender {
    override fun send(message: String, recipient: String) {
        println("Email to [$recipient]: [$message]")
    }
}

object SmsSender: NotificationSender {
    override fun send(message: String, recipient: String) {
        println("SMS to [$recipient]: [$message]")
    }
}