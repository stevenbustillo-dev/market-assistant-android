package ui.widgets

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import ui.theme.Priority
import ui.theme.Theme
import ui.theme.Typography

@Composable
fun Label(
    text: String,
    modifier: Modifier = Modifier,
    priority: Priority = Priority.NEUTRAL,
    inverse: Boolean = false,
    accent: Boolean = false,
    typography: Typography = Typography.BODY,
    disabled: Boolean = false,
    align: TextAlign = TextAlign.Start,
    minLines: Int = 1,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    val colors =
        if (inverse) Theme.getInverseSchemeColors(priority) else Theme.getSchemeColors(priority)
    val color = if (accent) {
        if (disabled) colors.accentDisabled else colors.accent
    } else {
        if (disabled) colors.foregroundDisabled else colors.foreground
    }

    val fontValues = Theme.getTypography(typography)

    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontFamily = fontValues.family,
        fontSize = fontValues.size,
        lineHeight = fontValues.line,
        fontWeight = fontValues.weight,
        fontStyle = fontValues.style,
        letterSpacing = fontValues.spacing,
        textAlign = align,
        minLines = minLines,
        maxLines = maxLines,
        overflow = overflow,
    )
}