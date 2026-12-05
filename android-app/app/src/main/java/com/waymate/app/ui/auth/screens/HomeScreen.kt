package com.waymate.app.ui.auth.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.waymate.app.ui.theme.*
import kotlinx.coroutines.launch

private enum class RideType { SHARED, PRIVATE }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userEmail: String?,
    userId: String?,
    isLoading: Boolean,
    snackbarHostState: SnackbarHostState,
    onRefreshSessionClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onDeleteAccountClick: () -> Unit
) {
    var rideType by remember { mutableStateOf(RideType.SHARED) }
    var flight by remember { mutableStateOf("") }
    var airport by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }
    var passengers by remember { mutableIntStateOf(1) }
    var luggage by remember { mutableIntStateOf(0) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val name = userEmail
        ?.substringBefore('@')
        ?.replaceFirstChar { it.uppercase() }
        ?: "there"

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Account?", color = ObsidianInk) },
            text = {
                Text(
                    "This permanently deactivates your WayMate account and revokes all active sessions.",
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
                    Text("Delete", color = ErrorCrimson)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel", color = ObsidianInk)
                }
            },
            containerColor = WarmBeigeSurface
        )
    }

    Scaffold(
        containerColor = WarmCreamBackground,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            NavigationBar(
                containerColor = WarmBeigeSurface,
                tonalElevation = 0.dp
            ) {
                val navItems = listOf(
                    Icons.Outlined.Home to "Home",
                    Icons.Outlined.Luggage to "My Rides",
                    Icons.Outlined.MailOutline to "Inbox",
                    Icons.Outlined.PersonOutline to "Profile"
                )
                navItems.forEachIndexed { index, (icon, label) ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = ObsidianInk,
                            selectedTextColor = ObsidianInk,
                            indicatorColor = WarmStoneSurface,
                            unselectedIconColor = MutedStoneText,
                            unselectedTextColor = MutedStoneText
                        )
                    )
                }
            }
        }
    ) { insets ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(insets)
                .background(WarmCreamBackground)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Good day, $name",
                        style = MaterialTheme.typography.headlineSmall,
                        color = ObsidianInk,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "Where are we heading today?",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedStoneText
                    )
                }

                IconButton(onClick = { }) {
                    BadgedBox(badge = { Badge(containerColor = ErrorCrimson) }) {
                        Icon(
                            imageVector = Icons.Outlined.NotificationsNone,
                            contentDescription = "Notifications",
                            tint = ObsidianInk
                        )
                    }
                }

                Spacer(modifier = Modifier.width(4.dp))

                Surface(
                    shape = CircleShape,
                    color = WarmStoneSurface,
                    border = BorderStroke(1.dp, BorderTaupe),
                    modifier = Modifier.size(42.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = name.take(1).uppercase(),
                            color = ObsidianInk,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Active ride section is intentionally omitted until an authenticated ride endpoint exists.

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Plan your ride",
                        style = MaterialTheme.typography.titleLarge,
                        color = ObsidianInk,
                        fontWeight = FontWeight.SemiBold
                    )

                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = WarmBeigeSurface,
                        border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.75f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                                SegmentedButton(
                                    selected = rideType == RideType.SHARED,
                                    onClick = { rideType = RideType.SHARED },
                                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                                    colors = SegmentedButtonDefaults.colors(
                                        activeContainerColor = ObsidianPrimary,
                                        activeContentColor = WarmCreamBackground,
                                        activeBorderColor = BorderTaupe,
                                        inactiveContainerColor = WarmCreamBackground,
                                        inactiveContentColor = ObsidianInk,
                                        inactiveBorderColor = BorderTaupe
                                    ),
                                    label = { Text("Shared Pool") }
                                )
                                SegmentedButton(
                                    selected = rideType == RideType.PRIVATE,
                                    onClick = { rideType = RideType.PRIVATE },
                                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                                    colors = SegmentedButtonDefaults.colors(
                                        activeContainerColor = ObsidianPrimary,
                                        activeContentColor = WarmCreamBackground,
                                        activeBorderColor = BorderTaupe,
                                        inactiveContainerColor = WarmCreamBackground,
                                        inactiveContentColor = ObsidianInk,
                                        inactiveBorderColor = BorderTaupe
                                    ),
                                    label = { Text("Private Cab") }
                                )
                            }

                            HomeField(
                                label = "Flight number",
                                value = flight,
                                onValueChange = { flight = it.uppercase() },
                                icon = Icons.Outlined.Flight,
                                capitalization = KeyboardCapitalization.Characters
                            )
                            HomeField(
                                label = "Airport / terminal",
                                value = airport,
                                onValueChange = { airport = it },
                                icon = Icons.Outlined.LocationOn
                            )
                            HomeField(
                                label = "Drop destination",
                                value = destination,
                                onValueChange = { destination = it },
                                icon = Icons.Outlined.Place
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Stepper(
                                    label = "Passengers",
                                    value = passengers,
                                    minimum = 1,
                                    decrement = { passengers = (passengers - 1).coerceAtLeast(1) },
                                    increment = { passengers++ },
                                    modifier = Modifier.weight(1f)
                                )
                                Stepper(
                                    label = "Luggage",
                                    value = luggage,
                                    minimum = 0,
                                    decrement = { luggage = (luggage - 1).coerceAtLeast(0) },
                                    increment = { luggage++ },
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Button(
                                onClick = {
                                    when {
                                        flight.isBlank() || airport.isBlank() || destination.isBlank() -> {
                                            scope.launch {
                                                snackbarHostState.showSnackbar(
                                                    "Enter your flight, airport, and destination to continue."
                                                )
                                            }
                                        }
                                        else -> {
                                            scope.launch {
                                                snackbarHostState.showSnackbar(
                                                    "Ride booking is not available yet."
                                                )
                                            }
                                        }
                                    }
                                },
                                enabled = !isLoading,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ObsidianPrimary,
                                    contentColor = WarmCreamBackground
                                )
                            ) {
                                if (isLoading) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(20.dp),
                                        color = WarmCreamBackground,
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Text(
                                        text = if (rideType == RideType.SHARED) {
                                            "Find Matching Pools"
                                        } else {
                                            "Find a Private Cab"
                                        },
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        imageVector = Icons.Outlined.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            Text(
                                text = "Matching and booking will be available when ride services are connected.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedStoneText
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Open pools",
                            style = MaterialTheme.typography.titleLarge,
                            color = ObsidianInk,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "Departing soon",
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedStoneText
                        )
                    }

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = WarmBeigeSurface,
                            border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.7f)),
                            modifier = Modifier.width(260.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.FlightTakeoff,
                                    contentDescription = null,
                                    tint = WarmUmberSecondary,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = "No open pools yet",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ObsidianInk
                                )
                                Text(
                                    text = "Published pools departing soon will appear here.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MutedStoneText
                                )
                            }
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = WarmStoneSurface,
                    border = BorderStroke(1.dp, BorderTaupe.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Account",
                            style = MaterialTheme.typography.titleMedium,
                            color = ObsidianInk,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = userEmail.orEmpty(),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedStoneText
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(
                                onClick = onRefreshSessionClick,
                                enabled = !isLoading
                            ) {
                                Text("Refresh", color = ObsidianInk)
                            }
                            TextButton(
                                onClick = onLogoutClick,
                                enabled = !isLoading
                            ) {
                                Text("Log out", color = ObsidianInk)
                            }
                            TextButton(
                                onClick = { showDeleteDialog = true },
                                enabled = !isLoading
                            ) {
                                Text("Delete account", color = ErrorCrimson)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

@Composable
private fun HomeField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    icon: ImageVector,
    capitalization: KeyboardCapitalization = KeyboardCapitalization.Sentences
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null) },
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        keyboardOptions = KeyboardOptions(capitalization = capitalization),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = ObsidianInk,
            unfocusedBorderColor = BorderTaupe,
            focusedLabelColor = ObsidianInk,
            unfocusedLabelColor = MutedStoneText,
            focusedLeadingIconColor = ObsidianInk,
            unfocusedLeadingIconColor = MutedStoneText,
            focusedTextColor = ObsidianInk,
            unfocusedTextColor = ObsidianInk,
            cursorColor = ObsidianInk
        )
    )
}

@Composable
private fun Stepper(
    label: String,
    value: Int,
    minimum: Int,
    decrement: () -> Unit,
    increment: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MutedStoneText
        )
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = WarmCreamBackground,
            border = BorderStroke(1.dp, BorderTaupe)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = decrement,
                    enabled = value > minimum,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Remove,
                        contentDescription = "Decrease $label",
                        tint = ObsidianInk
                    )
                }
                Text(
                    text = value.toString(),
                    style = MaterialTheme.typography.titleMedium,
                    color = ObsidianInk,
                    fontWeight = FontWeight.SemiBold
                )
                IconButton(
                    onClick = increment,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Add,
                        contentDescription = "Increase $label",
                        tint = ObsidianInk
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenPreview() {
    WayMateTheme {
        HomeScreen(
            userEmail = "traveler@waymate.app",
            userId = null,
            isLoading = false,
            snackbarHostState = remember { SnackbarHostState() },
            onRefreshSessionClick = {},
            onLogoutClick = {},
            onDeleteAccountClick = {}
        )
    }
}