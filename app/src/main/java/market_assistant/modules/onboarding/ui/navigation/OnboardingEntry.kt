package market_assistant.modules.onboarding.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface OnboardingEntry : NavKey {
    @Serializable
    data object WelcomeEntry : OnboardingEntry
}