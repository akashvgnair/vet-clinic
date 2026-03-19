package com.akashvgnair.vetClinic.oops

import java.math.BigDecimal
import java.util.Currency

data class Money(val value: BigDecimal, val currency: Currency): Comparable<Money> {
    operator fun plus(otherMoney: Money): Money {
        if(currency != otherMoney.currency) {
            throw IllegalArgumentException("Currencies are different")
        }

        return Money(value.add(otherMoney.value), currency)
    }

    operator fun minus(otherMoney: Money): Money {
        if(currency != otherMoney.currency) {
            throw IllegalArgumentException("Currencies are different")
        }

        return Money(value.subtract(otherMoney.value), currency)
    }

    operator fun times(multiplier: Int): Money {
        return Money(value.multiply(BigDecimal.valueOf(multiplier.toLong())), currency)
    }

    override operator fun compareTo(otherMoney: Money): Int {
        if(currency != otherMoney.currency) {
            throw IllegalArgumentException("Currencies are different")
        }
        return value.compareTo(otherMoney.value)
    }
}