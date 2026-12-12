package market_assistant.modules.calculator.domain

import market_assistant.modules.core.domain.Money

data class Product(
    val description: String,
    val price: Money,
    val unitsPerPackage: Int,
    val amountPerUnit: Double,
    val measurement: Measurement,
) {
    init {
        require(description.isNotEmpty()) {
            "description is required"
        }
        require(unitsPerPackage >= 1) {
            "units per package must be at least 1"
        }
        require(amountPerUnit > 0) {
            "amount per unit must be greater than 0"
        }
    }

//    fun getPriceByAmount(): Double =
//        (price.amount / price.factor) / (unitsPerPackage * amountPerUnit * measurement.factor)

    fun getAmountByPrice(): Double =
        (unitsPerPackage * amountPerUnit * measurement.factor) / (price.amount / price.factor)
}