package ui.transformers

import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer

class DecimalInputTransformation(
    private val allowNegatives: Boolean = false,
    private val integerDigits: Int = Int.MAX_VALUE,
    private val decimalDigits: Int = 0,
) : InputTransformation {
    init {
        require(decimalDigits >= 0) {
            "decimalDigits must be greater than or equal to 0"
        }
    }

    override fun TextFieldBuffer.transformInput() {
        val raw = asCharSequence()

        val integers = StringBuilder()
        val fractions = StringBuilder()

        var isNegative = false
        var isFraction = false

        for ((index, char) in raw.withIndex()) {
            when (char) {
                '-' if allowNegatives && index == 0 -> {
                    isNegative = !isNegative
                }

                '.' if !isFraction && decimalDigits > 0 -> {
                    isFraction = true
                }

                '.' if decimalDigits == 0 && allowNegatives && index == 0 -> {
                    isNegative = !isNegative
                }

                in '0'..'9' -> {
                    if (isFraction) {
                        if (fractions.length < decimalDigits) {
                            fractions.append(char)
                        }
                    } else {
                        if (integers.length < integerDigits) {
                            integers.append(char)
                        }
                    }
                }
            }
        }

        val output = buildString {
            if (isNegative) {
                append('-')
            }
            append(
                integers.trimStart('0').ifEmpty {
                    if (integers.isNotEmpty() || fractions.isNotEmpty()) '0' else ""
                },
            )
            if (isFraction) {
                append('.')
                append(fractions)
            }
        }

        if (output == raw.toString()) {
            return
        }
        replace(0, length, output)
    }
}