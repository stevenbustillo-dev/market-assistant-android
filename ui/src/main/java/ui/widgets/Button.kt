package ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import ui.theme.Border
import ui.theme.Priority
import ui.theme.Radius
import ui.theme.Shadow
import ui.theme.Spacing
import ui.theme.Theme
import ui.theme.dropShadows

@Composable
fun Button(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    priority: Priority = Priority.NEUTRAL,
    inverse: Boolean = false,
    alpha: Boolean = false,
    shadow: Shadow = Shadow.NONE,
    vertical: Spacing = Spacing.SM,
    horizontal: Spacing = Spacing.SM,
    border: Border = Border.NONE,
    radius: Radius = Radius.MD,
    disabled: Boolean = false,
    contentAlignment: Alignment = Alignment.Center,
    content: @Composable (BoxScope.() -> Unit),
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val currentColors =
        if (inverse) Theme.getInverseSchemeColors(priority) else Theme.getSchemeColors(priority)

    val backgroundColor =
        if (disabled) currentColors.subtleDisabled.copy(alpha = (if (alpha) 16f else 255f) / 255f)
        else if (isPressed) currentColors.subtlePressed.copy(alpha = (if (alpha) 32f else 255f) / 255f)
        else currentColors.subtle.copy(alpha = (if (alpha) 16f else 255f) / 255f)

    val shape = RoundedCornerShape(Theme.getRadius(radius))

    Box(
        modifier = modifier
            .dropShadows(
                shape = shape,
                shadow = shadow,
                color = currentColors.shadow,
                disabled = disabled || alpha
            )
            .clip(shape)
            .clickable(
                enabled = !disabled,
                role = Role.Button,
                interactionSource = interactionSource,
                onClick = onClick
            )
            .background(
                color = backgroundColor,
                shape = shape,
            )
            .then(
                other = if (border == Border.NONE) Modifier else {
                    val inversedColors =
                        if (inverse) Theme.getSchemeColors(priority) else Theme.getInverseSchemeColors(
                            priority
                        )

                    val borderColor = if (disabled) inversedColors.subtleDisabled
                    else if (isPressed) inversedColors.subtlePressed
                    else inversedColors.subtle

                    Modifier.border(
                        width = Theme.getBorder(border),
                        color = borderColor,
                        shape = shape,
                    )
                }
            )
            .padding(
                vertical = Theme.getSpacing(vertical),
                horizontal = Theme.getSpacing(horizontal),
            ),
        contentAlignment = contentAlignment,
        content = content,
    )
}