package market_assistant.modules.onboarding.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import market_assistant.R
import ui.theme.Priority
import ui.theme.Radius
import ui.theme.Size
import ui.theme.Spacing
import ui.theme.Theme
import ui.theme.Typography
import ui.widgets.Button
import ui.widgets.Icon
import ui.widgets.Label

@Composable
fun WelcomeView(onGetStartedPress: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Theme.getSchemeColors(
                            Priority.PRIMARY
                        ).background,
                        Theme.getSchemeColors(Priority.PRIMARY).surface,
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
                    .padding(paddingValues)
                    .padding(Theme.getSpacing(Spacing.LG)),
            ) {
                Spacer(modifier = Modifier.weight(1f))

                Box(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .clip(CircleShape)
                        .background(
                            Theme.getSchemeColors(
                                Priority.PRIMARY
                            ).surface
                        )
                        .padding(Theme.getSpacing(Spacing.XL)),
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.shopping_cart_24px),
                        priority = Priority.PRIMARY,
                        size = Size.XL6,
                    )
                }

                Spacer(modifier = Modifier.height(Theme.getSpacing(Spacing.MD)))

                Label(
                    text = stringResource(R.string.app_name),
                    modifier = Modifier.fillMaxWidth(),
                    typography = Typography.CAPTION,
                    align = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(Theme.getSpacing(Spacing.XS)))

                Label(
                    text = stringResource(R.string.onboarding_welcome_description),
                    modifier = Modifier.fillMaxWidth(),
                    align = TextAlign.Center,
                )

                Spacer(modifier = Modifier.weight(2f))

                Button(
                    onClick = onGetStartedPress,
                    modifier = Modifier.fillMaxWidth(),
                    priority = Priority.PRIMARY,
                    vertical = Spacing.MD,
                    radius = Radius.XL,
                ) {
                    Label(
                        text = stringResource(R.string.onboarding_welcome_action_get_started),
                        typography = Typography.CAPTION,
                        align = TextAlign.Center,
                    )
                }
            }
        }
    }
}