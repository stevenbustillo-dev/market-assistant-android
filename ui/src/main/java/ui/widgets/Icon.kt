package ui.widgets

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import ui.theme.Priority
import ui.theme.Size
import ui.theme.Theme

@Composable
fun Icon(
    painter: Painter,
    modifier: Modifier = Modifier,
    description: String? = null,
    priority: Priority = Priority.NEUTRAL,
    inverse: Boolean = false,
    accent: Boolean = false,
    size: Size = Size.MD,
    disabled: Boolean = false,
) {
    val colors =
        if (inverse) Theme.getInverseSchemeColors(priority) else Theme.getSchemeColors(priority)
    val fill = if (accent) {
        if (disabled) colors.accentDisabled else colors.accent
    } else {
        if (disabled) colors.foregroundDisabled else colors.foreground
    }

    Image(
        modifier = modifier.size(Theme.getSize(size)),
        painter = painter,
        contentDescription = description,
        colorFilter = ColorFilter.tint(color = fill),
    )
}