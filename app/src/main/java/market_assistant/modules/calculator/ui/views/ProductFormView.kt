package market_assistant.modules.calculator.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.maxLengthTrim
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.drop
import market_assistant.R
import market_assistant.modules.calculator.ui.view_models.ProductFormViewModel
import market_assistant.modules.core.ui.FieldException
import ui.theme.Priority
import ui.theme.Spacing
import ui.theme.Theme
import ui.transformers.DecimalInputTransformation
import ui.widgets.Field
import ui.widgets.FieldLayout
import ui.widgets.Header
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun ProductFormView(
    productIndex: Int?,
    onBack: () -> Unit,
    viewModel: ProductFormViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel.productNameState) {
        @OptIn(FlowPreview::class) snapshotFlow {
            viewModel.productNameState.text
        }.debounce(250.milliseconds).drop(1).collectLatest {
            viewModel.handleProductNameChange()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Theme.getSchemeColors(
                            Priority.NEUTRAL
                        ).background,
                        Theme.getSchemeColors(Priority.NEUTRAL).surface,
                    ),
                )
            ),
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            contentColor = Theme.getSchemeColors(
                Priority.NEUTRAL
            ).foreground,
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        bottom = paddingValues.calculateBottomPadding(),
                        start = paddingValues.calculateStartPadding(layoutDirection = LocalLayoutDirection.current),
                        end = paddingValues.calculateEndPadding(layoutDirection = LocalLayoutDirection.current),
                    ),
            ) {
                Header(
                    title = stringResource(R.string.calculator_product_form_add_title),
                    priority = Priority.PRIMARY,
                    topOffset = paddingValues.calculateTopPadding(),
                    leading = painterResource(R.drawable.arrow_back_ios_new_24px),
                    onLeadingClick = onBack,
                )

                Column(
                    modifier = Modifier.padding(Theme.getSpacing(Spacing.LG)),
                    verticalArrangement = Arrangement.spacedBy(Theme.getSpacing(Spacing.LG)),
                ) {
                    FieldLayout(
                        priority = Priority.PRIMARY,
                        title = stringResource(R.string.calculator_product_form_product_name_title),
                        hint = when (uiState.productNameException) {
                            FieldException.REQUIRED -> stringResource(R.string.calculator_product_form_product_name_required)
                            else -> null
                        },
                        hasError = uiState.productNameException != null,
                        counterValue = viewModel.productNameState.text.length,
                        counterLimit = 20,
                    ) {
                        Field(
                            state = viewModel.productNameState,
                            placeholder = stringResource(R.string.calculator_product_form_product_name_placeholder),
                            priority = Priority.PRIMARY,
                            leading = painterResource(R.drawable.drive_file_rename_24px),
                            inputTransformation = InputTransformation.maxLengthTrim(20),
                            onBlur = { viewModel.handleProductNameChange() }
                        )
                    }

                    FieldLayout(priority = Priority.PRIMARY) {
                        Field(
                            priority = Priority.PRIMARY,
                            leading = painterResource(R.drawable.package_2_24px),
                            inputTransformation = DecimalInputTransformation(integerDigits = 4),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}