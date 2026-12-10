package market_assistant.modules.calculator.ui.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.dropUnlessResumed

@Composable
fun ProductFormView(onGoBackPress: () -> Unit) {
    Scaffold { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            Button(onClick = dropUnlessResumed { onGoBackPress() }) {
                Text("Go Back!")
            }
            Text("Product view!!!")
        }
    }
}