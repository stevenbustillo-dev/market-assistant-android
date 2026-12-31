package market_assistant.modules.calculator.ui.states

import market_assistant.modules.core.ui.FieldException

data class ProductFormUiState(
    val productNameException: FieldException? = null,
) {
    fun handleProductNameChange(text: String): ProductFormUiState = this.copy(
        productNameException = when {
            text.isEmpty() -> FieldException.REQUIRED
            else -> null
        }
    )
}