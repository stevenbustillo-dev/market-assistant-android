package market_assistant.modules.calculator.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface CalculatorEntry : NavKey {
    @Serializable
    data object ComparisonEntry : CalculatorEntry

    @Serializable
    data class ProductFormEntry(val productIndex: Int? = null) : CalculatorEntry
}