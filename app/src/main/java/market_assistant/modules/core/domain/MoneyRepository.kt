package market_assistant.modules.core.domain

interface MoneyRepository {
    /**
     * Obtain the current factor for the selected currency, based on [Currency.default].
     */
    suspend fun getMoneyWithFactor(amount: Double, currency: Currency): Result<Money>
}