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
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import market_assistant.R
import ui.theme.Priority
import ui.theme.Spacing
import ui.theme.Theme
import ui.transformers.DecimalInputTransformation
import ui.widgets.Field
import ui.widgets.FieldLayout
import ui.widgets.Header

@Composable
fun ProductFormView(productIndex: Int?, onBack: () -> Unit) {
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
                        hint = stringResource(R.string.calculator_product_form_product_name_required),
                        hasError = true,
                        counterValue = 0,
                        counterLimit = 20,
                    ) {
                        Field(
                            placeholder = stringResource(R.string.calculator_product_form_product_name_placeholder),
                            priority = Priority.PRIMARY,
                            leading = painterResource(R.drawable.drive_file_rename_24px),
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