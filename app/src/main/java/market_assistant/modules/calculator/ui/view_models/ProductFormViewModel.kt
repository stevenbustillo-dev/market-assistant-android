package market_assistant.modules.calculator.ui.view_models

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.SavedStateHandleSaveableApi
import androidx.lifecycle.viewmodel.compose.saveable
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import market_assistant.modules.calculator.ui.states.ProductFormUiState
import javax.inject.Inject

@HiltViewModel
class ProductFormViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val _uiState = MutableStateFlow(value = ProductFormUiState())
    val uiState = _uiState.asStateFlow()

    @OptIn(SavedStateHandleSaveableApi::class)
    val productNameState: TextFieldState by savedStateHandle.saveable(saver = TextFieldState.Saver) {
        TextFieldState()
    }

    fun handleProductNameChange() {
        _uiState.update {
            it.handleProductNameChange(productNameState.text.toString())
        }
    }

    override fun onCleared() {
        println("ProductFormViewModel destroyed!!!")
    }
}