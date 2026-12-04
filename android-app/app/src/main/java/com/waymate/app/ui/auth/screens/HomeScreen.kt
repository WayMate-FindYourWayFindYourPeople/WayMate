package com.waymate.app.ui.auth.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.waymate.app.ui.components.AuthScreenShell
import com.waymate.app.ui.components.WayMateBrandMark
import com.waymate.app.ui.components.WayMateOutlinedButton
import com.waymate.app.ui.components.WayMatePrimaryButton
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.DarkUmberInk
import com.waymate.app.ui.theme.ErrorCrimson
import com.waymate.app.ui.theme.MutedSandSurface
import com.waymate.app.ui.theme.MutedStoneText
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.WarmLinenContainer
import com.waymate.app.ui.theme.WarmStoneSurface
import com.waymate.app.ui.theme.WarmUmberSecondary
import com.waymate.app.ui.theme.WayMateTheme
import com.waymate.app.ui.theme.WayMateWordmarkStyle

@Composable
fun HomeScreen(
    userEmail: String?,
    isSessionVerified: Boolean,
    isLoading: Boolean,
    snackbarHostState: SnackbarHostState,
    onRefreshSessionClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onDeleteAccountClick: () -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            containerColor = PureWhiteSurface,
            title = {
                Text(
                    text = "Delete Account?",
                    style = MaterialTheme.typography.titleLarge,
                    color = ObsidianInk
                )
            },
            text = {
                Text(
                    text = "This permanently deactivates your WayMate account and revokes all active sessions.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedStoneText
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onDeleteAccountClick()
                    }
                ) {
                    Text("Delete", color = ErrorCrimson, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel", color = ObsidianInk)
                }
            }
        )
    }

    AuthScreenShell(
        snackbarHostState = snackbarHostState,
        showHeaderAccent = true,
        onBackClick = null
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                WayMateBrandMark(modifier = Modifier.size(44.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "WayMate",
                        style = WayMateWordmarkStyle.copy(fontSize = MaterialTheme.typography.headlineMedium.fontSize),
                        color = ObsidianInk
                    )
                    Text(
                        text = "Account & Session",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedStoneText
                    )
                }
            }

            Surface(
                shape = CircleShape,
                color = WarmLinenContainer,
                border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.VerifiedUser,
                        contentDescription = null,
                        tint = DarkUmberInk,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Active",
                        style = MaterialTheme.typography.labelMedium,
                        color = DarkUmberInk
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Session card backed strictly by /api/auth/me and local AuthSession (raw userId hidden)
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Authenticated Session",
                    style = MaterialTheme.typography.titleMedium,
                    color = ObsidianInk
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = WarmStoneSurface,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.MailOutline,
                            contentDescription = null,
                            tint = WarmUmberSecondary,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (!userEmail.isNullOrBlank()) "Email" else "Account",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStoneText
                        )
                        Text(
                            text = userEmail?.takeIf { it.isNotBlank() } ?: "Signed in with WayMate",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                            color = ObsidianInk
                        )
                    }
                }

                HorizontalDivider(color = MutedSandSurface, thickness = 1.dp)

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = WarmStoneSurface,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VerifiedUser,
                            contentDescription = null,
                            tint = WarmUmberSecondary,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Session Status",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStoneText
                        )
                        Text(
                            text = if (isSessionVerified) {
                                "Verified with WayMate"
                            } else {
                                "Tap Verify Session to confirm"
                            },
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = ObsidianInk
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = WarmStoneSurface,
            border = BorderStroke(1.dp, MutedSandSurface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Your account session is authenticated. Airport ride pooling and profile endpoints are pending backend implementation.",
                style = MaterialTheme.typography.bodySmall,
                color = MutedStoneText,
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(14.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        WayMatePrimaryButton(
            text = "Verify Session",
            onClick = onRefreshSessionClick,
            isLoading = isLoading,
            showArrow = false
        )

        Spacer(modifier = Modifier.height(12.dp))

        WayMateOutlinedButton(
            text = "Log Out",
            onClick = onLogoutClick,
            enabled = !isLoading
        )

        Spacer(modifier = Modifier.height(18.dp))

        TextButton(
            onClick = { showDeleteDialog = true },
            enabled = !isLoading
        ) {
            Icon(
                imageVector = Icons.Outlined.DeleteOutline,
                contentDescription = null,
                tint = ErrorCrimson,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Delete Account",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = ErrorCrimson
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    WayMateTheme {
        HomeScreen(
            userEmail = "traveler@waymate.app",
            isSessionVerified = true,
            isLoading = false,
            snackbarHostState = SnackbarHostState(),
            onRefreshSessionClick = {},
            onLogoutClick = {},
            onDeleteAccountClick = {}
        )
    }
}
