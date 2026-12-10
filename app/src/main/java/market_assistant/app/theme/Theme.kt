package market_assistant.app.theme

import androidx.compose.runtime.Composable
import ui.theme.SchemePreference
import ui.theme.Theme

@Composable
fun MarketAssistantTheme(content: @Composable () -> Unit) {
    Theme(
        schemePreference = SchemePreference.SYSTEM,
        colors = colors,
        typographies = typographies,
        borders = borders,
        radii = radii,
        spaces = spaces,
        sizes = sizes,
        shadows = shadows,
        // lightColorScheme = ,
        // darkColorScheme = ,
        dynamicColor = true,
        // shapes = ,
        // typography = ,
        content = content
    )
}