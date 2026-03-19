package com.akashvgnair.vetClinic.oops

sealed class PaymentResult {
    data class Success(val transactionId: String): PaymentResult()
    data class InsufficientFunds(val shortfall: Double): PaymentResult()
    data class Declined(val reason: String): PaymentResult()
}


fun handlePayment(result: PaymentResult) {
    when(result) {
        is PaymentResult.Success -> {
            println("Transaction is successful. ${result.transactionId}")
        }
        is PaymentResult.InsufficientFunds -> {
            println("Insufficient funds in the account. It was not successful. ${result.shortfall}")
        }
        is PaymentResult.Declined -> {
            println("Transaction declined. ${result.reason}")
        }
    }
}