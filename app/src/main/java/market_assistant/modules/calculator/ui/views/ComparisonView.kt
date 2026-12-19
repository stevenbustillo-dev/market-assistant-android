package market_assistant.modules.calculator.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import market_assistant.R
import market_assistant.modules.calculator.domain.Product
import ui.theme.Priority
import ui.theme.Radius
import ui.theme.Size
import ui.theme.Spacing
import ui.theme.Theme
import ui.theme.Typography
import ui.widgets.Button
import ui.widgets.Header
import ui.widgets.Icon
import ui.widgets.Label

@Composable
fun ComparisonView(onAddProduct: () -> Unit, products: List<Product>, loading: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Theme.getSchemeColors(Priority.NEUTRAL).surface,
                        Theme.getSchemeColors(
                            Priority.NEUTRAL
                        ).background,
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
                    title = stringResource(R.string.calculator_comparison_header),
                    priority = Priority.PRIMARY,
                    topOffset = paddingValues.calculateTopPadding(),
                    trailing = if (loading) painterResource(R.drawable.update_24px) else null,
                )

                Column(
                    modifier = Modifier.padding(Theme.getSpacing(Spacing.LG)),
                ) {
                    if (products.isEmpty()) InitialState(
                        modifier = Modifier.weight(1f),
                        onAddProduct = onAddProduct,
                    ) else CalculableState()

                    Button(
                        onClick = onAddProduct,
                        modifier = Modifier.fillMaxWidth(),
                        priority = Priority.PRIMARY,
                        vertical = Spacing.MD,
                        radius = Radius.XL,
                    ) {
                        Label(
                            text = stringResource(R.string.calculator_comparison_action_add_product),
                            typography = Typography.CAPTION,
                            align = TextAlign.Center,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun InitialState(modifier: Modifier, onAddProduct: () -> Unit) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onAddProduct,
            priority = Priority.PRIMARY,
            vertical = Spacing.XL,
            horizontal = Spacing.XL,
            radius = Radius.FULL,
        ) {
            Icon(
                painter = painterResource(R.drawable.add_shopping_cart_24px),
                priority = Priority.PRIMARY,
                size = Size.XL6,
            )
        }

        Spacer(modifier = Modifier.height(Theme.getSpacing(Spacing.MD)))

        Label(
            text = stringResource(R.string.calculator_comparison_title),
            modifier = Modifier.fillMaxWidth(),
            typography = Typography.CAPTION,
            align = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(Theme.getSpacing(Spacing.XS)))

        Label(
            text = stringResource(R.string.calculator_comparison_description),
            modifier = Modifier.fillMaxWidth(),
            align = TextAlign.Center,
        )

        Spacer(modifier = Modifier.weight(2f))
    }
}

@Composable
private fun CalculableState() {
    Label("Calculable State!")
}