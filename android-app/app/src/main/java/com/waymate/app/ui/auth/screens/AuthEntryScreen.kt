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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.waymate.app.ui.components.AuthScreenShell
import com.waymate.app.ui.components.GoogleGIcon
import com.waymate.app.ui.components.OrDivider
import com.waymate.app.ui.components.WayMateBrandMark
import com.waymate.app.ui.components.WayMateOutlinedButton
import com.waymate.app.ui.components.WayMatePrimaryButton
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.MutedStoneText
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.WayMateTheme

@Composable
fun AuthEntryScreen(
    isLoading: Boolean,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onContinueWithGoogleClick: () -> Unit,
    onCreateWithEmailClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = true,
        onBackClick = onBackClick
    ) {
        WayMateBrandMark(modifier = Modifier.size(56.dp))

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Get Started",
            style = MaterialTheme.typography.headlineMedium,
            color = ObsidianInk,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Choose how you'd like to set up your WayMate account.",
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
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                WayMateOutlinedButton(
                    text = if (isLoading) "Connecting..." else "Continue with Google",
                    onClick = onContinueWithGoogleClick,
                    enabled = !isLoading,
                    leadingIcon = { GoogleGIcon(modifier = Modifier.size(20.dp)) }
                )

                OrDivider()

                WayMatePrimaryButton(
                    text = "Create Account with Email",
                    onClick = onCreateWithEmailClick,
                    enabled = !isLoading,
                    showArrow = true
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account? ",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedStoneText
            )
            Text(
                text = "Sign In",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = ObsidianInk,
                modifier = Modifier
                    .clickable(enabled = !isLoading, onClick = onLoginClick)
                    .padding(vertical = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AuthEntryScreenPreview() {
    WayMateTheme {
        AuthEntryScreen(
            isLoading = false,
            snackbarHostState = SnackbarHostState(),
            onBackClick = {},
            onContinueWithGoogleClick = {},
            onCreateWithEmailClick = {},
            onLoginClick = {}
        )
    }
}
