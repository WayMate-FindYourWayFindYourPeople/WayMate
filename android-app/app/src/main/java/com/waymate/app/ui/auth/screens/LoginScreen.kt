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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import com.waymate.app.ui.components.AuthScreenShell
import com.waymate.app.ui.components.GoogleGIcon
import com.waymate.app.ui.components.OrDivider
import com.waymate.app.ui.components.WayMateBrandMark
import com.waymate.app.ui.components.WayMateOutlinedButton
import com.waymate.app.ui.components.WayMatePrimaryButton
import com.waymate.app.ui.components.WayMateTextField
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.MutedStoneText
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.ObsidianPrimary
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.WarmUmberSecondary
import com.waymate.app.ui.theme.WayMateTheme

@Composable
fun LoginScreen(
    email: String,
    password: String,
    rememberMe: Boolean,
    isLoading: Boolean,
    emailError: String?,
    passwordError: String?,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRememberMeChange: (Boolean) -> Unit,
    onForgotPasswordClick: () -> Unit,
    onLoginClick: () -> Unit,
    onGoogleSignInClick: () -> Unit,
    onCreateAccountClick: () -> Unit
) {
    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = true,
        onBackClick = onBackClick
    ) {
        WayMateBrandMark(modifier = Modifier.size(56.dp))

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Welcome Back",
            style = MaterialTheme.typography.headlineMedium,
            color = ObsidianInk,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Sign in to continue your WayMate journey.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedStoneText,
            textAlign = TextAlign.Center
        )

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
                    imeAction = ImeAction.Next
                )

                Spacer(modifier = Modifier.height(12.dp))

                WayMateTextField(
                    value = password,
                    onValueChange = onPasswordChange,
                    label = "Password",
                    placeholder = "Enter your password",
                    leadingIcon = Icons.Outlined.Lock,
                    isPassword = true,
                    errorMessage = passwordError,
                    imeAction = ImeAction.Done,
                    onImeAction = onLoginClick
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable(enabled = !isLoading) { onRememberMeChange(!rememberMe) }
                    ) {
                        Checkbox(
                            checked = rememberMe,
                            onCheckedChange = onRememberMeChange,
                            enabled = !isLoading,
                            colors = CheckboxDefaults.colors(
                                checkedColor = ObsidianPrimary,
                                uncheckedColor = BorderTaupe,
                                checkmarkColor = PureWhiteSurface
                            )
                        )
                        Text(
                            text = "Remember Me",
                            style = MaterialTheme.typography.bodySmall,
                            color = ObsidianInk
                        )
                    }

                    Text(
                        text = "Forgot Password?",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = WarmUmberSecondary,
                        modifier = Modifier
                            .clickable(enabled = !isLoading, onClick = onForgotPasswordClick)
                            .padding(vertical = 6.dp, horizontal = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                WayMatePrimaryButton(
                    text = "Sign In",
                    onClick = onLoginClick,
                    isLoading = isLoading,
                    showArrow = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                OrDivider()

                Spacer(modifier = Modifier.height(16.dp))

                WayMateOutlinedButton(
                    text = "Continue with Google",
                    onClick = onGoogleSignInClick,
                    enabled = !isLoading,
                    leadingIcon = { GoogleGIcon(modifier = Modifier.size(20.dp)) }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Don't have an account? ",
                style = MaterialTheme.typography.bodySmall,
                color = MutedStoneText
            )
            Text(
                text = "Create Account",
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = ObsidianInk,
                modifier = Modifier
                    .clickable(enabled = !isLoading, onClick = onCreateAccountClick)
                    .padding(vertical = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    WayMateTheme {
        LoginScreen(
            email = "",
            password = "",
            rememberMe = true,
            isLoading = false,
            emailError = null,
            passwordError = null,
            snackbarHostState = SnackbarHostState(),
            onBackClick = {},
            onEmailChange = {},
            onPasswordChange = {},
            onRememberMeChange = {},
            onForgotPasswordClick = {},
            onLoginClick = {},
            onGoogleSignInClick = {},
            onCreateAccountClick = {}
        )
    }
}
