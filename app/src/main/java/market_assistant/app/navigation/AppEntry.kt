package market_assistant.app.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppEntry : NavKey {
    @Serializable
    data object OnboardingEntry : AppEntry

    @Serializable
    data object CalculatorEntry : AppEntry
}