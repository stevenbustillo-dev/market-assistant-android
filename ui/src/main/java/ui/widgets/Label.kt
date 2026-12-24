package ui.widgets

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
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

    val font = Theme.getTypography(typography)

    BasicText(
        text = text,
        modifier = modifier,
        style = TextStyle(
            color = color,
            fontFamily = font.family,
            fontSize = font.size,
            lineHeight = font.line,
            fontWeight = font.weight,
            fontStyle = font.style,
            letterSpacing = font.spacing,
            textAlign = align,
        ),
        minLines = minLines,
        maxLines = maxLines,
        overflow = overflow,
    )
}