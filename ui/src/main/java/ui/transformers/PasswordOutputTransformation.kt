package ui.transformers

import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer

class PasswordOutputTransformation(
    private val mask: Char = '\u25CF', // Black Circle ●
) : OutputTransformation {
    override fun TextFieldBuffer.transformOutput() {
        if (length == 0) {
            return
        }
        replace(0, length, mask.toString().repeat(length))
    }
}