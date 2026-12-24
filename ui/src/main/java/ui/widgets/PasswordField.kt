package ui.widgets

import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import ui.R
import ui.theme.Border
import ui.theme.Priority
import ui.theme.Radius
import ui.theme.Shadow
import ui.theme.Spacing
import ui.transformers.PasswordOutputTransformation

@Composable
fun PasswordField(
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    state: TextFieldState = rememberTextFieldState(initialText = ""),
    inputTransformation: InputTransformation? = null,
    imeAction: ImeAction = ImeAction.Done,
    priority: Priority = Priority.NEUTRAL,
    alpha: Boolean = false,
    shadow: Shadow = Shadow.NONE,
    vertical: Spacing = Spacing.SM,
    horizontal: Spacing = Spacing.SM,
    border: Border = Border.HAIRLINE,
    radius: Radius = Radius.MD,
    leading: Painter? = null,
    leadingContent: @Composable ((interactionSource: InteractionSource) -> Unit)? = null,
    readOnly: Boolean = false,
    disabled: Boolean = false,
) {
    var showPassword by remember { mutableStateOf(false) }

    Field(
        modifier = modifier,
        placeholder = placeholder,
        state = state,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            autoCorrectEnabled = false,
            imeAction = imeAction,
        ),
        inputTransformation = inputTransformation,
        outputTransformation = if (showPassword) null else PasswordOutputTransformation(),
        priority = priority,
        alpha = alpha,
        shadow = shadow,
        vertical = vertical,
        horizontal = horizontal,
        border = border,
        radius = radius,
        leading = leading,
        leadingContent = leadingContent,
        trailingContent = { interactionSource ->
            val isFocused by interactionSource.collectIsFocusedAsState()

            Button(
                onClick = {
                    if (readOnly) {
                        return@Button
                    }
                    showPassword = !showPassword
                },
                priority = priority,
                alpha = true,
                vertical = Spacing.NONE,
                horizontal = Spacing.NONE,
                disabled = disabled,
            ) {
                Icon(
                    modifier = Modifier.alpha(if (disabled) 0.5f else 1f),
                    painter = painterResource(
                        id = if (showPassword) R.drawable.visibility_off_24px
                        else R.drawable.visibility_24px,
                    ),
                    priority = priority,
                    accent = isFocused,
                )
            }
        },
        readOnly = readOnly,
        disabled = disabled,
    )
}