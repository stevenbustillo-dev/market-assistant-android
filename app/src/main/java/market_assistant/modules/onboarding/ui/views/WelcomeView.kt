package market_assistant.modules.onboarding.ui.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.dropUnlessResumed
import market_assistant.R
import ui.theme.Priority
import ui.theme.Theme

@Composable
fun WelcomeView(onGetStartedPress: () -> Unit) {
    Scaffold(
        containerColor = Theme.getSchemeColors(Priority.NEUTRAL).background,
        contentColor = Theme.getSchemeColors(
            Priority.NEUTRAL
        ).foreground,
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            Text("Welcome view -> ${stringResource(R.string.app_name)}!")
            Button(onClick = dropUnlessResumed { onGetStartedPress() }) {
                Text("To Home!")
            }
        }
    }
}