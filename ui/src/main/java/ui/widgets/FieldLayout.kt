package ui.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import ui.theme.Priority
import ui.theme.Spacing
import ui.theme.Theme
import ui.theme.Typography

@Composable
fun FieldLayout(
    modifier: Modifier = Modifier,
    priority: Priority = Priority.NEUTRAL,
    title: String? = null,
    titleContent: @Composable (() -> Unit)? = null,
    counterValue: Int? = null,
    counterLimit: Int? = null,
    hint: String? = null,
    hintContent: @Composable (() -> Unit)? = null,
    hasError: Boolean = false,
    disabled: Boolean = false,
    content: @Composable (() -> Unit),
) {
    val hasTitle = !title.isNullOrEmpty() || titleContent != null
    val hasHint = !hint.isNullOrEmpty() || hintContent != null
    val hasCounterValue = counterValue != null && counterValue >= 0
    val hasCounterLimit = counterLimit != null && counterLimit > 0

    if (!hasTitle && !hasHint) {
        return content()
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            Theme.getSpacing(
                Spacing.XS
            )
        ),
    ) {
        if (hasTitle || hasCounterValue) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Theme.getSpacing(Spacing.XS)),
                horizontalArrangement = Arrangement.spacedBy(
                    Theme.getSpacing(
                        Spacing.XS
                    )
                )
            ) {
                when {
                    titleContent != null -> titleContent()
                    !title.isNullOrEmpty() -> Label(
                        text = title,
                        modifier = Modifier.padding(horizontal = Theme.getSpacing(Spacing.XS)),
                        priority = priority,
                        typography = Typography.LABEL,
                        disabled = disabled,
                        maxLines = 1,
                    )
                }

                if (hasCounterValue) {
                    Label(
                        text = "$counterValue${if (hasCounterLimit) " / $counterLimit" else ""}",
                        modifier = Modifier.weight(1f),
                        priority = Priority.NEUTRAL,
                        typography = Typography.HINT,
                        disabled = disabled,
                        align = TextAlign.End,
                    )
                }
            }
        }

        content()

        when {
            hintContent != null -> hintContent()
            !hint.isNullOrEmpty() -> Label(
                text = hint,
                modifier = Modifier.padding(horizontal = Theme.getSpacing(Spacing.XS)),
                priority = if (hasError) Priority.DANGER else priority,
                accent = hasError,
                typography = Typography.HINT,
                disabled = disabled,
                maxLines = 1,
            )
        }
    }
}