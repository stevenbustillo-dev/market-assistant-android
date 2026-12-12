package market_assistant.modules.calculator.domain

import market_assistant.modules.core.domain.Translations

data class Measurement(
    val code: String,
    val translations: Translations,
    val category: MeasurementCategory,
    val factor: Double,
    val isBaseMeasurement: Boolean = false,
) {
    init {
        require(factor > 0) {
            "factor must be greater than 0"
        }
    }
}