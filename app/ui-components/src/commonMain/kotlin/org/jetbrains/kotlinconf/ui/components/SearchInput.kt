package org.jetbrains.kotlinconf.ui.components

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import org.jetbrains.kotlinconf.ui.theme.KotlinConfTheme
import org.jetbrains.kotlinconf.ui.utils.ComponentPreview

@Composable
internal fun SearchInput(
    textFieldState: TextFieldState,
    hint: String,
    focusRequester: FocusRequester,
    modifier: Modifier = Modifier,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val focusManager = LocalFocusManager.current

    Box(
        modifier = modifier,
        contentAlignment = Alignment.CenterStart,
    ) {
        BasicTextField(
            state = textFieldState,
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester),
            interactionSource = interactionSource,
            lineLimits = TextFieldLineLimits.SingleLine,
            textStyle = KotlinConfTheme.typography.text1
                .copy(color = KotlinConfTheme.colors.primaryText),
            cursorBrush = SolidColor(KotlinConfTheme.colors.primaryText),
            keyboardOptions = KeyboardOptions(
                autoCorrectEnabled = false,
                imeAction = ImeAction.Done
            ),
            onKeyboardAction = {
                focusManager.clearFocus()
            },
        )
        androidx.compose.animation.AnimatedVisibility(
            textFieldState.text.isEmpty(),
            enter = fadeIn(tween(10)),
            exit = fadeOut(tween(10)),
        ) {
            Text(
                text = hint,
                style = KotlinConfTheme.typography.text1,
                color = KotlinConfTheme.colors.placeholderText
            )
        }
    }
}

@ComponentPreview
@Composable
private fun SearchInputEmptyPreview() {
    SearchInput(
        textFieldState = rememberTextFieldState(),
        hint = "Search...",
        focusRequester = remember { FocusRequester() },
    )
}

@ComponentPreview
@Composable
private fun SearchInputWithTextPreview() {
    SearchInput(
        textFieldState = rememberTextFieldState("Kotlin"),
        hint = "Search...",
        focusRequester = remember { FocusRequester() },
    )
}
