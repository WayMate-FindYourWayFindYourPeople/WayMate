package com.waymate.app.ui.auth.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.style.TextOverflow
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
import com.waymate.app.ui.theme.WarmUmberSecondary
import com.waymate.app.ui.theme.WayMateTheme

@Composable
fun VerifyEmailScreen(
    email: String,
    emailSubmitted: Boolean,
    otp: String,
    secondsRemaining: Int,
    isLoading: Boolean,
    emailError: String?,
    otpError: String?,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onEmailChange: (String) -> Unit,
    onSendOtpClick: () -> Unit,
    onChangeEmailClick: () -> Unit,
    onOtpChange: (String) -> Unit,
    onVerifyClick: () -> Unit
) {
    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = false,
        onBackClick = onBackClick,
        topBarTrailing = {
            WayMateStepBadge(stepText = if (emailSubmitted) "Step 2 of 3" else "Step 1 of 3")
        }
    ) {
        AuthHeaderEmblem(
            type = AuthEmblemType.ENVELOPE,
            modifier = Modifier.size(68.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Verify Your Email",
            style = MaterialTheme.typography.headlineMedium,
            color = ObsidianInk,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (emailSubmitted) {
                "Enter the 6-digit verification code sent to your email."
            } else {
                "We'll send a 6-digit OTP to confirm your email address."
            },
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
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (!emailSubmitted) {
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
                } else {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = WarmStoneSurface,
                        border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.MailOutline,
                                    contentDescription = null,
                                    tint = WarmUmberSecondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = email,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = ObsidianInk,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Change",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = ObsidianInk,
                                modifier = Modifier
                                    .clickable(enabled = !isLoading, onClick = onChangeEmailClick)
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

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
                        onResendClick = onSendOtpClick,
                        isLoading = isLoading
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    WayMatePrimaryButton(
                        text = "Verify Email",
                        onClick = onVerifyClick,
                        isLoading = isLoading,
                        enabled = otp.length == 6,
                        showArrow = true
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun VerifyEmailScreenPreview() {
    WayMateTheme {
        VerifyEmailScreen(
            email = "name@gmail.com",
            emailSubmitted = true,
            otp = "4",
            secondsRemaining = 58,
            isLoading = false,
            emailError = null,
            otpError = null,
            snackbarHostState = SnackbarHostState(),
            onBackClick = {},
            onEmailChange = {},
            onSendOtpClick = {},
            onChangeEmailClick = {},
            onOtpChange = {},
            onVerifyClick = {}
        )
    }
}
