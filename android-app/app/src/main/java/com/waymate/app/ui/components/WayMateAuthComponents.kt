package com.waymate.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.DarkUmberInk
import com.waymate.app.ui.theme.ErrorCrimson
import com.waymate.app.ui.theme.MutedSandSurface
import com.waymate.app.ui.theme.MutedStoneText
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.ObsidianPrimary
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.WarmCreamBackground
import com.waymate.app.ui.theme.WarmLinenContainer
import com.waymate.app.ui.theme.WarmStoneSurface
import com.waymate.app.ui.theme.WarmTaupeAccent
import com.waymate.app.ui.theme.WarmUmberSecondary
import java.util.Locale

@Composable
fun AuthScreenShell(
    snackbarHostState: SnackbarHostState,
    showHeaderAccent: Boolean = false,
    onBackClick: (() -> Unit)? = null,
    topBarTrailing: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        containerColor = WarmCreamBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .navigationBarsPadding()
                    .imePadding()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = ObsidianInk,
                    contentColor = PureWhiteSurface,
                    actionColor = WarmLinenContainer,
                    shape = RoundedCornerShape(14.dp)
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(WarmCreamBackground)
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            if (showHeaderAccent) {
                SubtleHeaderBand(
                    modifier = Modifier.align(Alignment.TopCenter),
                    height = 104.dp
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 480.dp)
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .imePadding()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (onBackClick != null || topBarTrailing != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        if (onBackClick != null) {
                            Surface(
                                shape = CircleShape,
                                color = WarmStoneSurface,
                                border = BorderStroke(1.dp, MutedSandSurface),
                                modifier = Modifier.size(40.dp)
                            ) {
                                IconButton(
                                    onClick = onBackClick,
                                    modifier = Modifier.fillMaxSize()
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                        contentDescription = "Back",
                                        tint = ObsidianInk,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        } else {
                            Spacer(modifier = Modifier.size(40.dp))
                        }

                        if (topBarTrailing != null) {
                            topBarTrailing()
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                } else {
                    Spacer(modifier = Modifier.height(32.dp))
                }

                content()

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun WayMateStepBadge(
    stepText: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = CircleShape,
        color = WarmLinenContainer,
        modifier = modifier
    ) {
        Text(
            text = stepText,
            style = MaterialTheme.typography.labelMedium,
            color = DarkUmberInk,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
        )
    }
}

@Composable
fun WayMatePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    enabled: Boolean = true,
    showArrow: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled && !isLoading,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ObsidianPrimary,
            contentColor = PureWhiteSurface,
            disabledContainerColor = ObsidianInk.copy(alpha = 0.42f),
            disabledContentColor = PureWhiteSurface.copy(alpha = 0.85f)
        ),
        contentPadding = PaddingValues(horizontal = 20.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = PureWhiteSurface,
                strokeWidth = 2.2.dp
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge
            )
            if (showArrow) {
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun WayMateSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = WarmLinenContainer,
            contentColor = ObsidianInk,
            disabledContainerColor = WarmStoneSurface,
            disabledContentColor = MutedStoneText
        ),
        contentPadding = PaddingValues(horizontal = 20.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun WayMateOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, BorderTaupe),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = PureWhiteSurface,
            contentColor = ObsidianInk,
            disabledContentColor = MutedStoneText
        ),
        contentPadding = PaddingValues(horizontal = 20.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        if (leadingIcon != null) {
            leadingIcon()
            Spacer(modifier = Modifier.width(10.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = if (enabled) ObsidianInk else MutedStoneText
        )
    }
}

@Composable
fun WayMateTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector,
    modifier: Modifier = Modifier,
    label: String? = null,
    isPassword: Boolean = false,
    readOnly: Boolean = false,
    errorMessage: String? = null,
    trailingContent: (@Composable () -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: (() -> Unit)? = null
) {
    var passwordVisible by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        if (!label.isNullOrBlank()) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = WarmUmberSecondary,
                modifier = Modifier.padding(start = 2.dp, bottom = 6.dp)
            )
        }
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            readOnly = readOnly,
            singleLine = true,
            isError = errorMessage != null,
            placeholder = {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmTaupeAccent
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = if (errorMessage != null) ErrorCrimson else WarmUmberSecondary,
                    modifier = Modifier.size(20.dp)
                )
            },
            trailingIcon = {
                when {
                    trailingContent != null -> trailingContent()
                    isPassword -> {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                contentDescription = if (passwordVisible) "Hide password" else "Show password",
                                tint = MutedStoneText,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            },
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = if (isPassword) KeyboardType.Password else keyboardType,
                imeAction = imeAction
            ),
            keyboardActions = KeyboardActions(
                onDone = { onImeAction?.invoke() },
                onNext = { onImeAction?.invoke() },
                onSend = { onImeAction?.invoke() }
            ),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = PureWhiteSurface,
                unfocusedContainerColor = PureWhiteSurface,
                disabledContainerColor = WarmStoneSurface,
                errorContainerColor = PureWhiteSurface,
                focusedBorderColor = ObsidianInk,
                unfocusedBorderColor = BorderTaupe,
                errorBorderColor = ErrorCrimson,
                focusedTextColor = ObsidianInk,
                unfocusedTextColor = ObsidianInk,
                cursorColor = ObsidianPrimary
            ),
            modifier = Modifier.fillMaxWidth()
        )
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = ErrorCrimson,
                modifier = Modifier.padding(start = 6.dp, top = 4.dp)
            )
        }
    }
}

@Composable
fun OtpSegmentedInput(
    otp: String,
    onOtpChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    onComplete: (() -> Unit)? = null
) {
    val focusRequester = remember { FocusRequester() }
    var isFocused by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clickable { focusRequester.requestFocus() },
        contentAlignment = Alignment.Center
    ) {
        BasicTextField(
            value = otp,
            onValueChange = { raw ->
                val filtered = raw.filter { it.isDigit() }.take(6)
                onOtpChange(filtered)
                if (filtered.length == 6 && otp.length < 6) {
                    onComplete?.invoke()
                }
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = { if (otp.length == 6) onComplete?.invoke() }
            ),
            cursorBrush = SolidColor(Color.Transparent),
            modifier = Modifier
                .size(1.dp)
                .alpha(0.01f)
                .focusRequester(focusRequester)
                .onFocusChanged { isFocused = it.isFocused }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(6) { index ->
                val char = otp.getOrNull(index)?.toString() ?: ""
                val isActiveCell = isFocused && (index == otp.length || (otp.length == 6 && index == 5))
                val borderColor = when {
                    isError -> ErrorCrimson
                    isActiveCell -> ObsidianPrimary
                    char.isNotEmpty() -> WarmUmberSecondary
                    else -> BorderTaupe
                }
                val borderWidth = if (isActiveCell) 1.8.dp else 1.1.dp

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .background(PureWhiteSurface, RoundedCornerShape(12.dp))
                        .border(borderWidth, borderColor, RoundedCornerShape(12.dp))
                        .clickable { focusRequester.requestFocus() },
                    contentAlignment = Alignment.Center
                ) {
                    if (char.isNotEmpty()) {
                        Text(
                            text = char,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ObsidianInk,
                            textAlign = TextAlign.Center
                        )
                    } else if (isActiveCell) {
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .height(22.dp)
                                .background(ObsidianPrimary, RoundedCornerShape(1.dp))
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ResendOtpTimer(
    secondsRemaining: Int,
    onResendClick: () -> Unit,
    isLoading: Boolean = false
) {
    if (secondsRemaining > 0) {
        val mins = secondsRemaining / 60
        val secs = secondsRemaining % 60
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Resend code in ",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedStoneText
            )
            Text(
                text = String.format(Locale.US, "%02d:%02d", mins, secs),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = ObsidianInk
            )
        }
    } else {
        Text(
            text = if (isLoading) "Sending code..." else "Resend OTP",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = ObsidianInk,
            modifier = Modifier
                .clickable(enabled = !isLoading, onClick = onResendClick)
                .padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun OrDivider(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = MutedSandSurface
        )
        Text(
            text = "OR",
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
            color = WarmTaupeAccent,
            modifier = Modifier.padding(horizontal = 14.dp)
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = MutedSandSurface
        )
    }
}
