package market_assistant.app.navigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import market_assistant.modules.calculator.ui.navigation.CalculatorNavigation
import market_assistant.modules.onboarding.ui.navigation.OnboardingNavigation

@Composable
fun MarketAssistantNavigation() {
    val backStack = rememberNavBackStack(AppEntry.OnboardingEntry)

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
        transitionSpec = {
            slideInHorizontally(
                initialOffsetX = { it },
            ) togetherWith slideOutHorizontally(
                targetOffsetX = { -it },
            )
        },
        popTransitionSpec = {
            slideInHorizontally(
                initialOffsetX = { -it },
            ) togetherWith slideOutHorizontally(
                targetOffsetX = { it },
            )
        },
        predictivePopTransitionSpec = {
            slideInHorizontally(
                initialOffsetX = { -it },
            ) togetherWith slideOutHorizontally(
                targetOffsetX = { it },
            )
        },
        entryProvider = entryProvider {
            entry<AppEntry.OnboardingEntry> {
                OnboardingNavigation(onFinishOnboarding = {
                    backStack.clear()
                    backStack.add(AppEntry.CalculatorEntry)
                })
            }
            entry<AppEntry.CalculatorEntry> {
                CalculatorNavigation()
            }
        },
    )
}