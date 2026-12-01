package com.waymate.app.ui.auth.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.waymate.app.ui.components.WayMateBrandMark
import com.waymate.app.ui.components.WayMateOutlinedButton
import com.waymate.app.ui.components.WayMatePrimaryButton
import com.waymate.app.ui.components.WelcomeJourneyBackdrop
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.MutedStoneText
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.WarmLinenContainer
import com.waymate.app.ui.theme.WarmUmberSecondary
import com.waymate.app.ui.theme.WayMateTheme
import com.waymate.app.ui.theme.WayMateWordmarkStyle

@Composable
fun WelcomeScreen(
    onCreateAccountClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        WelcomeJourneyBackdrop()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 480.dp)
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = WarmLinenContainer,
                    border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.6f))
                ) {
                    Text(
                        text = "AIRPORT RIDESHARING",
                        style = MaterialTheme.typography.labelMedium,
                        color = WarmUmberSecondary,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                WayMateBrandMark(modifier = Modifier.size(72.dp))
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "WayMate",
                    style = WayMateWordmarkStyle,
                    color = ObsidianInk,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Smarter airport transfers, together.\nConnect with fellow travelers heading your way.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedStoneText,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = PureWhiteSurface,
                border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    WayMatePrimaryButton(
                        text = "Create Account",
                        onClick = onCreateAccountClick,
                        showArrow = true
                    )
                    WayMateOutlinedButton(
                        text = "Sign In",
                        onClick = onLoginClick
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WelcomeScreenPreview() {
    WayMateTheme {
        WelcomeScreen(
            onCreateAccountClick = {},
            onLoginClick = {}
        )
    }
}
