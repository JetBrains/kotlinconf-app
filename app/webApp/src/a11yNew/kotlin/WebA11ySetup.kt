import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewportConfiguration
import androidx.compose.ui.window.WebAccessibilityActivation

// CMP-10999 Workaround to save compatibility in e2e tests for 1.13 and 1.14 releases TODO Remove after 1.14.0 stable release and set WebAccessibilityActivation.Eager into main
@OptIn(ExperimentalComposeUiApi::class)
fun ComposeViewportConfiguration.setupWebA11y() {
    accessibilityActivation = WebAccessibilityActivation.Eager
}
