package market_assistant.modules.core.domain

data class Money(val amount: Double, val currency: Currency, val factor: Double = 1.0) {
    init {
        require(amount > 0) {
            "amount must be greater than 0"
        }
        require(factor > 0) {
            "factor must be greater than 0"
        }
    }
}