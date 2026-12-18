package ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.Dp
import ui.theme.Priority
import ui.theme.Radius
import ui.theme.Size
import ui.theme.Spacing
import ui.theme.Theme
import ui.theme.Typography

@Composable
fun Header(
    modifier: Modifier = Modifier,
    title: String? = null,
    priority: Priority = Priority.NEUTRAL,
    leading: Painter? = null,
    onLeadingClick: (() -> Unit)? = null,
    trailing: Painter? = null,
    onTrailingClick: (() -> Unit)? = null,
    topOffset: Dp? = null,
) {
    val hasActions =
        (leading != null && onLeadingClick != null) || (trailing != null && onTrailingClick != null)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = Theme.getSchemeColors(priority).surface)
            .padding(
                vertical = Theme.getSpacing(if (hasActions) Spacing.SM else Spacing.MD),
                horizontal = Theme.getSpacing(if (hasActions) Spacing.MD else Spacing.LG),
            )
            .then(
                other = if (topOffset == null) Modifier else Modifier.padding(top = topOffset)
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leading != null) Action(
            painter = leading,
            priority = priority,
            onClick = onLeadingClick,
        ) else if (trailing != null) Spacer(
            modifier = modifier.width(
                Theme.getSpacing(if (onTrailingClick == null) Spacing.MD else Spacing.XL)
            ),
        )

        Spacer(modifier = Modifier.weight(1f))

        if (title != null) Label(
            text = title,
            priority = priority,
            typography = Typography.CAPTION,
        )

        Spacer(modifier = Modifier.weight(1f))

        if (trailing != null) Action(
            painter = trailing,
            priority = priority,
            onClick = onTrailingClick,
        ) else if (leading != null) Spacer(
            modifier = modifier.width(
                Theme.getSpacing(if (onLeadingClick == null) Spacing.MD else Spacing.XL)
            ),
        )
    }
}

@Composable
private fun Action(painter: Painter, priority: Priority, onClick: (() -> Unit)? = null) {
    val actionIcon: @Composable () -> Unit =
        { Icon(painter = painter, size = Size.MD, priority = priority) }

    if (onClick == null) actionIcon()
    else Button(
        onClick = onClick,
        priority = priority,
        alpha = true,
        radius = Radius.FULL,
    ) {
        actionIcon()
    }
}