package market_assistant.modules.calculator.ui.states

import market_assistant.modules.calculator.domain.Measurement
import market_assistant.modules.calculator.domain.Product

data class CalculatorUiState(
    val loading: Boolean = true,
    val products: List<Product> = emptyList(),
    val baseMeasurement: Measurement? = null,
    val bestProduct: Product? = null,
) {
    fun startLoading() = this.copy(loading = true)
}