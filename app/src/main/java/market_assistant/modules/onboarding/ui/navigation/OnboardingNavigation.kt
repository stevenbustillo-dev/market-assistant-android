package market_assistant.modules.onboarding.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import market_assistant.modules.onboarding.ui.views.WelcomeView

@Composable
fun OnboardingNavigation(onFinishOnboarding: () -> Unit) {
    val backStack = rememberNavBackStack(OnboardingEntry.WelcomeEntry)

    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryDecorators = listOf(
            // default decorators for managing scenes and saving state
            rememberSaveableStateHolderNavEntryDecorator(),
            // view model store decorator
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<OnboardingEntry.WelcomeEntry> {
                WelcomeView(onGetStartedPress = onFinishOnboarding)
            }
        },
    )
}