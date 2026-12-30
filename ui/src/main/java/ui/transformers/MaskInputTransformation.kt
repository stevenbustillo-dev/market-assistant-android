package ui.transformers

import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer

class MaskInputTransformation(private val pattern: String) : InputTransformation {
    override fun TextFieldBuffer.transformInput() {
        val raw = asCharSequence()

        val output = StringBuilder(pattern.length)

        for ((index, token) in pattern.withIndex()) {
            if (index > raw.length) {
                break
            }

            val char = raw.getOrNull(index)

            println("Index $index, Token: $token, Char: $char")
            when (token) {
                '#' -> {
                    if (char != null && char in '0'..'9') {
                        output.append(char)
                    } else {
                        break
                    }
                }

                'A' -> {
                    if (char != null && char.isLetter()) {
                        output.append(char)
                    } else {
                        break
                    }
                }

                else -> {
                    when (char) {
                        token -> {
                            output.append(char)
                        }

                        null -> {
                            output.append(token)
                        }
                    }

                    if (originalText.length < raw.length || index < originalText.length - 1) {
                        continue
                    }
                    output.delete(output.length - minOf(2, output.length), output.length)
                }
            }
        }

        if (output.toString() == raw.toString()) {
            return
        }
        replace(0, length, output.toString())
    }
}