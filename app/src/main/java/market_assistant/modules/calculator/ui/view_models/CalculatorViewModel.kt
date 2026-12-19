package market_assistant.modules.calculator.ui.view_models

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import market_assistant.modules.calculator.domain.ProductRepository
import market_assistant.modules.calculator.ui.states.CalculatorUiState
import market_assistant.modules.core.ui.ViewModelCoroutineScope
import javax.inject.Inject

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    @ViewModelCoroutineScope private val coroutineScope: CoroutineScope,
) : ViewModel() {
    private val _uiState = MutableStateFlow(value = CalculatorUiState())
    val uiState = _uiState.asStateFlow()

    fun getCalculatorProducts() {
        coroutineScope.launch {
            _uiState.update { it.startLoading() }
            _uiState.update {
                it.copy(
                    loading = false,
                    products = productRepository.getAllProducts(),
                    baseMeasurement = productRepository.getProductsBaseMeasurement(),
                    bestProduct = productRepository.getBestProduct(),
                )
            }
        }
    }

    override fun onCleared() {
        coroutineScope.cancel()
    }
}