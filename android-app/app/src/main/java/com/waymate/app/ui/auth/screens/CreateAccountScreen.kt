package com.waymate.app.ui.auth.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.waymate.app.ui.components.AuthEmblemType
import com.waymate.app.ui.components.AuthHeaderEmblem
import com.waymate.app.ui.components.AuthScreenShell
import com.waymate.app.ui.components.WayMatePrimaryButton
import com.waymate.app.ui.components.WayMateStepBadge
import com.waymate.app.ui.components.WayMateTextField
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.MutedStoneText
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.ObsidianPrimary
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.WayMateTheme

@Composable
fun CreateAccountScreen(
    verifiedEmail: String,
    fullName: String,
    password: String,
    confirmPassword: String,
    isLoading: Boolean,
    fullNameError: String?,
    passwordError: String?,
    confirmPasswordError: String?,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onFullNameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onCreateAccountClick: () -> Unit
) {
    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = true,
        onBackClick = onBackClick,
        topBarTrailing = {
            WayMateStepBadge(stepText = "Step 3 of 3")
        }
    ) {
        AuthHeaderEmblem(
            type = AuthEmblemType.ENVELOPE_CHECK,
            modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Complete Profile",
            style = MaterialTheme.typography.headlineMedium,
            color = ObsidianInk,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Your email is verified. Set your name and password to finish.",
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
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                WayMateTextField(
                    value = verifiedEmail,
                    onValueChange = {},
                    label = "Verified Email",
                    placeholder = "Email",
                    leadingIcon = Icons.Outlined.MailOutline,
                    readOnly = true,
                    trailingContent = {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(ObsidianPrimary, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Email verified",
                                tint = PureWhiteSurface,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                )

                WayMateTextField(
                    value = fullName,
                    onValueChange = onFullNameChange,
                    label = "Full Name",
                    placeholder = "Your full name",
                    leadingIcon = Icons.Outlined.PersonOutline,
                    errorMessage = fullNameError,
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                )

                WayMateTextField(
                    value = password,
                    onValueChange = onPasswordChange,
                    label = "Password",
                    placeholder = "At least 8 characters",
                    leadingIcon = Icons.Outlined.Lock,
                    isPassword = true,
                    errorMessage = passwordError,
                    imeAction = ImeAction.Next
                )

                WayMateTextField(
                    value = confirmPassword,
                    onValueChange = onConfirmPasswordChange,
                    label = "Confirm Password",
                    placeholder = "Re-enter password",
                    leadingIcon = Icons.Outlined.Lock,
                    isPassword = true,
                    errorMessage = confirmPasswordError,
                    imeAction = ImeAction.Done,
                    onImeAction = onCreateAccountClick
                )

                Spacer(modifier = Modifier.height(4.dp))

                WayMatePrimaryButton(
                    text = "Create Account",
                    onClick = onCreateAccountClick,
                    isLoading = isLoading,
                    showArrow = true
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CreateAccountScreenPreview() {
    WayMateTheme {
        CreateAccountScreen(
            verifiedEmail = "name@gmail.com",
            fullName = "",
            password = "",
            confirmPassword = "",
            isLoading = false,
            fullNameError = null,
            passwordError = null,
            confirmPasswordError = null,
            snackbarHostState = SnackbarHostState(),
            onBackClick = {},
            onFullNameChange = {},
            onPasswordChange = {},
            onConfirmPasswordChange = {},
            onCreateAccountClick = {}
        )
    }
}
