package com.waymate.app.ui.auth.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.waymate.app.ui.components.AuthEmblemType
import com.waymate.app.ui.components.AuthHeaderEmblem
import com.waymate.app.ui.components.AuthScreenShell
import com.waymate.app.ui.components.OtpSegmentedInput
import com.waymate.app.ui.components.ResendOtpTimer
import com.waymate.app.ui.components.WayMatePrimaryButton
import com.waymate.app.ui.components.WayMateStepBadge
import com.waymate.app.ui.components.WayMateTextField
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.ErrorCrimson
import com.waymate.app.ui.theme.MutedStoneText
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.WarmStoneSurface
import com.waymate.app.ui.theme.WayMateTheme

@Composable
fun ForgotPasswordScreen(
    email: String,
    isLoading: Boolean,
    emailError: String?,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onEmailChange: (String) -> Unit,
    onSendOtpClick: () -> Unit
) {
    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = false,
        onBackClick = onBackClick,
        topBarTrailing = {
            WayMateStepBadge(stepText = "Step 1 of 3")
        }
    ) {
        AuthHeaderEmblem(
            type = AuthEmblemType.ENVELOPE_QUESTION,
            modifier = Modifier.size(68.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Forgot Password?",
            style = MaterialTheme.typography.headlineMedium,
            color = ObsidianInk,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Enter your registered email address and we'll send an OTP to reset your password.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedStoneText,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = PureWhiteSurface,
            border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.75f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                WayMateTextField(
                    value = email,
                    onValueChange = onEmailChange,
                    label = "Email Address",
                    placeholder = "name@example.com",
                    leadingIcon = Icons.Outlined.MailOutline,
                    errorMessage = emailError,
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Send,
                    onImeAction = onSendOtpClick
                )

                Spacer(modifier = Modifier.height(20.dp))

                WayMatePrimaryButton(
                    text = "Send OTP",
                    onClick = onSendOtpClick,
                    isLoading = isLoading,
                    showArrow = true
                )
            }
        }
    }
}

@Composable
fun VerifyResetOtpScreen(
    email: String,
    otp: String,
    secondsRemaining: Int,
    isLoading: Boolean,
    otpError: String?,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onOtpChange: (String) -> Unit,
    onResendClick: () -> Unit,
    onVerifyClick: () -> Unit
) {
    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = false,
        onBackClick = onBackClick,
        topBarTrailing = {
            WayMateStepBadge(stepText = "Step 2 of 3")
        }
    ) {
        AuthHeaderEmblem(
            type = AuthEmblemType.ENVELOPE_CHECK,
            modifier = Modifier.size(68.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Verify OTP",
            style = MaterialTheme.typography.headlineMedium,
            color = ObsidianInk,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Enter the 6-digit code sent to your email address.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedStoneText,
            textAlign = TextAlign.Center
        )

        if (email.isNotBlank()) {
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = WarmStoneSurface,
                border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.6f))
            ) {
                Text(
                    text = email,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = ObsidianInk,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = PureWhiteSurface,
            border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.75f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OtpSegmentedInput(
                    otp = otp,
                    onOtpChange = onOtpChange,
                    isError = otpError != null,
                    onComplete = { if (!isLoading) onVerifyClick() }
                )

                if (otpError != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = otpError,
                        style = MaterialTheme.typography.bodySmall,
                        color = ErrorCrimson,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                ResendOtpTimer(
                    secondsRemaining = secondsRemaining,
                    onResendClick = onResendClick,
                    isLoading = isLoading
                )

                Spacer(modifier = Modifier.height(20.dp))

                WayMatePrimaryButton(
                    text = "Verify",
                    onClick = onVerifyClick,
                    isLoading = isLoading,
                    enabled = otp.length == 6,
                    showArrow = true
                )
            }
        }
    }
}

@Composable
fun ChangePasswordScreen(
    newPassword: String,
    confirmPassword: String,
    isLoading: Boolean,
    newPasswordError: String?,
    confirmPasswordError: String?,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onNewPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onUpdatePasswordClick: () -> Unit
) {
    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = false,
        onBackClick = onBackClick,
        topBarTrailing = {
            WayMateStepBadge(stepText = "Step 3 of 3")
        }
    ) {
        AuthHeaderEmblem(
            type = AuthEmblemType.PADLOCK,
            modifier = Modifier.size(68.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Reset Password",
            style = MaterialTheme.typography.headlineMedium,
            color = ObsidianInk,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Choose a strong new password for your WayMate account.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedStoneText,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = PureWhiteSurface,
            border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.75f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                WayMateTextField(
                    value = newPassword,
                    onValueChange = onNewPasswordChange,
                    label = "New Password",
                    placeholder = "At least 8 characters",
                    leadingIcon = Icons.Outlined.Lock,
                    isPassword = true,
                    errorMessage = newPasswordError,
                    imeAction = ImeAction.Next
                )

                Spacer(modifier = Modifier.height(12.dp))

                WayMateTextField(
                    value = confirmPassword,
                    onValueChange = onConfirmPasswordChange,
                    label = "Confirm New Password",
                    placeholder = "Re-enter new password",
                    leadingIcon = Icons.Outlined.Lock,
                    isPassword = true,
                    errorMessage = confirmPasswordError,
                    imeAction = ImeAction.Done,
                    onImeAction = onUpdatePasswordClick
                )

                Spacer(modifier = Modifier.height(20.dp))

                WayMatePrimaryButton(
                    text = "Update Password",
                    onClick = onUpdatePasswordClick,
                    isLoading = isLoading,
                    showArrow = true
                )
            }
        }
    }
}

@Composable
fun PasswordUpdatedScreen(
    snackbarHostState: SnackbarHostState,
    onBackToLoginClick: () -> Unit
) {
    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = false,
        onBackClick = onBackToLoginClick
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        AuthHeaderEmblem(
            type = AuthEmblemType.SUCCESS_BADGE,
            modifier = Modifier.size(84.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Password Updated",
            style = MaterialTheme.typography.headlineMedium,
            color = ObsidianInk,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Your password has been changed and active sessions were revoked for security.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedStoneText,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(28.dp))

        WayMatePrimaryButton(
            text = "Back to Sign In",
            onClick = onBackToLoginClick,
            showArrow = true
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ForgotPasswordPreview() {
    WayMateTheme {
        ForgotPasswordScreen(
            email = "",
            isLoading = false,
            emailError = null,
            snackbarHostState = SnackbarHostState(),
            onBackClick = {},
            onEmailChange = {},
            onSendOtpClick = {}
        )
    }
}
