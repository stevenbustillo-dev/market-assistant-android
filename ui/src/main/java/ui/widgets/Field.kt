package ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import ui.theme.Border
import ui.theme.Priority
import ui.theme.Radius
import ui.theme.Scheme
import ui.theme.Shadow
import ui.theme.Spacing
import ui.theme.Theme
import ui.theme.Typography
import ui.theme.dropShadows

@Composable
fun Field(
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    state: TextFieldState = rememberTextFieldState(initialText = ""),
    onClick: (() -> Unit)? = null,
    onFocus: (() -> Unit)? = null,
    onBlur: (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    priority: Priority = Priority.NEUTRAL,
    alpha: Boolean = false,
    shadow: Shadow = Shadow.NONE,
    vertical: Spacing = Spacing.SM,
    horizontal: Spacing = Spacing.SM,
    border: Border = Border.HAIRLINE,
    radius: Radius = Radius.MD,
    leading: Painter? = null,
    trailing: Painter? = null,
    leadingContent: @Composable ((interactionSource: InteractionSource) -> Unit)? = null,
    trailingContent: @Composable ((interactionSource: InteractionSource) -> Unit)? = null,
    maxLines: Int = 1,
    readOnly: Boolean = false,
    disabled: Boolean = false,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect {
            when (it) {
                is FocusInteraction.Focus -> onFocus?.invoke()
                is FocusInteraction.Unfocus -> onBlur?.invoke()
            }
        }
    }

    val neutralColors = Theme.getSchemeColors(Priority.NEUTRAL)
    val colors = Theme.getSchemeColors(priority)
    val font = Theme.getTypography(Typography.INPUT)

    val shape = RoundedCornerShape(Theme.getRadius(radius))

    BasicTextField(
        state = state,
        modifier = modifier,
        interactionSource = interactionSource,
        keyboardOptions = keyboardOptions,
        inputTransformation = inputTransformation,
        outputTransformation = outputTransformation,
        readOnly = readOnly || onClick != null,
        enabled = !disabled,
        textStyle = TextStyle(
            color = if (disabled) neutralColors.foregroundDisabled else neutralColors.foreground,
            fontFamily = font.family,
            fontSize = font.size,
            lineHeight = font.line,
            fontWeight = font.weight,
            fontStyle = font.style,
            letterSpacing = font.spacing,
            textAlign = TextAlign.Start,
        ),
        lineLimits = if (maxLines == 1) TextFieldLineLimits.SingleLine
        else TextFieldLineLimits.MultiLine(
            minHeightInLines = 1,
            maxHeightInLines = maxLines,
        ),
        cursorBrush = SolidColor(value = colors.accent),
        decorator = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .dropShadows(
                        shape = shape,
                        shadow = shadow,
                        color = colors.shadow,
                        disabled = disabled || alpha,
                    )
                    .clip(shape)
                    .then(
                        other = if (onClick == null) Modifier else Modifier.clickable(
                            enabled = !disabled,
                            role = Role.Button,
                            interactionSource = interactionSource,
                            onClick = onClick,
                        )
                    )
                    .background(
                        color = when {
                            alpha -> if (disabled) colors.background else colors.surface
                            else -> if (disabled) neutralColors.background else neutralColors.surface
                        }.copy(
                            alpha = when {
                                !alpha -> when {
                                    disabled -> if (Theme.scheme == Scheme.LIGHT) 0.5f else 0.125f
                                    else -> 1f
                                }

                                disabled -> 0.125f
                                isFocused -> 0.25f
                                else -> 0.125f
                            }
                        )
                    )
                    .then(
                        other = if (border == Border.NONE) Modifier else {
                            val inversedColors = Theme.getInverseSchemeColors(priority)

                            Modifier.border(
                                width = Theme.getBorder(border),
                                color = when {
                                    disabled -> inversedColors.subtleDisabled
                                    isFocused -> inversedColors.subtlePressed
                                    else -> inversedColors.subtle
                                }.copy(
                                    alpha = when {
                                        disabled -> 0.125f
                                        else -> 1f
                                    },
                                ),
                                shape = shape,
                            )
                        }
                    )
                    .padding(
                        vertical = Theme.getSpacing(vertical),
                        horizontal = Theme.getSpacing(horizontal),
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Theme.getSpacing(horizontal))
            ) {
                when {
                    leadingContent != null -> leadingContent(interactionSource)
                    leading != null -> Icon(
                        modifier = Modifier.alpha(if (disabled) 0.5f else 1f),
                        painter = leading,
                        priority = priority,
                        accent = isFocused,
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = with(receiver = LocalDensity.current) {
                            font.line.toDp()
                        }), contentAlignment = Alignment.CenterStart
                ) {
                    if (state.text.isEmpty() && !placeholder.isNullOrEmpty()) Label(
                        modifier = Modifier.alpha(0.75f),
                        maxLines = maxLines,
                        text = placeholder,
                        typography = Typography.INPUT,
                    )
                    innerTextField()
                }

                when {
                    trailingContent != null -> trailingContent(interactionSource)
                    trailing != null -> Icon(
                        modifier = Modifier.alpha(if (disabled) 0.5f else 1f),
                        painter = trailing,
                        priority = priority,
                        accent = isFocused,
                    )
                }
            }
        },
    )
}