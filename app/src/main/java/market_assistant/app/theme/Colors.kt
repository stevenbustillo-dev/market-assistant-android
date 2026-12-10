package market_assistant.app.theme

import androidx.compose.ui.graphics.Color
import ui.theme.Colors
import ui.theme.Priority
import ui.theme.Scheme

private val tokens: Map<Scheme, Map<Priority, Map<Int, Color>>> = mapOf(
    Scheme.LIGHT to mapOf(
        Priority.NEUTRAL to mapOf(
            100 to Color(0xFFf9f8fb),
            200 to Color(0xFFefeef1),
            300 to Color(0xFFdfdee2),
            400 to Color(0xFFcfced2),
            500 to Color(0xFFbfbec1),
            600 to Color(0xFF858488),
            700 to Color(0xFF6b6a6d),
            800 to Color(0xFF4d4c4f),
        ),
        Priority.PRIMARY to mapOf(
            100 to Color(0xFFf9f8fb),
            200 to Color(0xFFf0edf7),
            300 to Color(0xFFe2dcf1),
            400 to Color(0xFFdac5ff),
            500 to Color(0xFFceb0ff),
            600 to Color(0xFF8d7dac),
            700 to Color(0xFF795baa),
            800 to Color(0xFF57407b),
        ),
        Priority.SECONDARY to mapOf(
            100 to Color(0xFFf5f9f8),
            200 to Color(0xFFe4f1ee),
            300 to Color(0xFFcae4de),
            400 to Color(0xFF88decd),
            500 to Color(0xFF4cd3bc),
            600 to Color(0xFF4d9084),
            700 to Color(0xFF007b68),
            800 to Color(0xFF00584a),
        ),
        Priority.DANGER to mapOf(
            100 to Color(0xFFfbf8f5),
            200 to Color(0xFFf6ede5),
            300 to Color(0xFFefdbcd),
            400 to Color(0xFFfcc496),
            500 to Color(0xFFfaae6e),
            600 to Color(0xFFa77c59),
            700 to Color(0xFF9f5804),
            800 to Color(0xFF733e03),
        ),
    ),
    Scheme.DARK to mapOf(
        Priority.NEUTRAL to mapOf(
            100 to Color(0xFFe4e3e7),
            200 to Color(0xFFb9b8bc),
            300 to Color(0xFF8b8a8d),
            400 to Color(0xFF79787b),
            500 to Color(0xFF706f72),
            600 to Color(0xFF666568),
            700 to Color(0xFF3a3a3c),
            800 to Color(0xFF2b2a2d),
        ),
        Priority.PRIMARY to mapOf(
            100 to Color(0xFFeadfff),
            200 to Color(0xFFcaa9ff),
            300 to Color(0xFF9085a6),
            400 to Color(0xFF8967bf),
            500 to Color(0xFF7f5fb2),
            600 to Color(0xFF6d6085),
            700 to Color(0xFF3e364d),
            800 to Color(0xFF2d2739),
        ),
        Priority.SECONDARY to mapOf(
            100 to Color(0xFFc0ede3),
            200 to Color(0xFF2bceb7),
            300 to Color(0xFF679389),
            400 to Color(0xFF008a75),
            500 to Color(0xFF00806c),
            600 to Color(0xFF396f65),
            700 to Color(0xFF1e3f39),
            800 to Color(0xFF152e2a),
        ),
        Priority.DANGER to mapOf(
            100 to Color(0xFFfedec5),
            200 to Color(0xFFf9a65f),
            300 to Color(0xFFa2846d),
            400 to Color(0xFFb26405),
            500 to Color(0xFFa65c02),
            600 to Color(0xFF815f43),
            700 to Color(0xFF4a3524),
            800 to Color(0xFF37271a),
        ),
    ),
)

private fun buildPriorityColors(scheme: Scheme): Map<Priority, Colors> {
    return Priority.entries.associateWith { priority ->
        val currentPriorityColors = tokens.getValue(scheme).getValue(priority)
        if (scheme == Scheme.LIGHT) {
            Colors(
                background = currentPriorityColors.getValue(200),

                surface = currentPriorityColors.getValue(100),

                subtle = currentPriorityColors.getValue(400),
                subtlePressed = currentPriorityColors.getValue(500),
                subtleDisabled = currentPriorityColors.getValue(300),

                accent = currentPriorityColors.getValue(700),
                accentDisabled = currentPriorityColors.getValue(600),

                foreground = currentPriorityColors.getValue(800),
                foregroundDisabled = currentPriorityColors.getValue(600),

                shadow = currentPriorityColors.getValue(700).copy(alpha = 64f / 255f),
            )
        } else {
            Colors(
                background = currentPriorityColors.getValue(800),

                surface = currentPriorityColors.getValue(700),

                subtle = currentPriorityColors.getValue(400),
                subtlePressed = currentPriorityColors.getValue(500),
                subtleDisabled = currentPriorityColors.getValue(600),

                accent = currentPriorityColors.getValue(200),
                accentDisabled = currentPriorityColors.getValue(300),

                foreground = currentPriorityColors.getValue(100),
                foregroundDisabled = currentPriorityColors.getValue(300),

                shadow = currentPriorityColors.getValue(200).copy(alpha = 64f / 255f),
            )
        }
    }
}

internal val colors: Map<Scheme, Map<Priority, Colors>> =
    Scheme.entries.associateWith { scheme -> buildPriorityColors(scheme) }