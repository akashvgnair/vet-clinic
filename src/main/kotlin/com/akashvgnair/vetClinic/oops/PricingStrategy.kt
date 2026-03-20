package com.akashvgnair.vetClinic.oops

interface PricingStrategy {
    fun calculate(basePrice: Double): Double
}

object StandardPricing: PricingStrategy {
    override fun calculate(basePrice: Double): Double {
        return basePrice
    }
}

object EmergencyPricing: PricingStrategy {
    override fun calculate(basePrice: Double): Double {
        return 2 * basePrice
    }
}

object LoyaltyPricing: PricingStrategy {
    override fun calculate(basePrice: Double): Double {
        return 0.9 * basePrice
    }

}