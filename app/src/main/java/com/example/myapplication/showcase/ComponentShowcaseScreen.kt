
package com.example.myapplication.ui.showcase

import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.*

@Composable
fun ComponentShowcaseScreen(
    useDynamic: Boolean,
    onDynamicChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var expanded by rememberSaveable { mutableStateOf(false) }
    var rating by rememberSaveable { mutableIntStateOf(0) }

    var status by rememberSaveable {
        mutableStateOf(Status.Pending)
    }

    val dynamicSupported =
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // HEADER
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "ComponentKit",
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    text = "A collection of reusable UI components.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline
            )

            // THEME SETTINGS
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Appearance",
                    style = MaterialTheme.typography.titleMedium
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Dynamic color")

                        Text(
                            text = if (dynamicSupported) {
                                "Use wallpaper colors"
                            } else {
                                "Requires Android 12 or newer"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Switch(
                        checked = useDynamic && dynamicSupported,
                        onCheckedChange = onDynamicChange,
                        enabled = dynamicSupported
                    )
                }
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline
            )

            // TEXT FIELD
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Text field",
                    style = MaterialTheme.typography.titleMedium
                )

                KitTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = "Enter your name",
                    errorMessage = if (name.length > 20) {
                        "Maximum 20 characters"
                    } else null
                )
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline
            )

            // BUTTONS
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Buttons",
                    style = MaterialTheme.typography.titleMedium
                )

                KitButton(
                    text = "Next status",
                    onClick = {
                        status = Status.values()[
                            (status.ordinal + 1) % Status.values().size
                        ]
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                KitButton(
                    text = "Reset status",
                    onClick = {
                        status = Status.Pending
                    },
                    style = KitButtonStyle.Outlined,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline
            )

            // STATUS CHIP
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Status",
                    style = MaterialTheme.typography.titleMedium
                )

                StatusChip(status = status)
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline
            )

            // EXPANDABLE CARD
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Expandable card",
                    style = MaterialTheme.typography.titleMedium
                )

                KitCard(
                    title = "Lab 2-D",
                    subtitle = "Tap to view component details",
                    expanded = expanded,
                    onExpandedChange = { expanded = it },
                    trailing = {
                        StatusChip(status = status)
                    }
                ) {
                    Text(
                        text = "Hello, ${
                            name.ifBlank { "student" }
                        }!",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "This component uses MaterialTheme and supports animated expansion.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline
            )

            // CUSTOM RATING COMPONENT
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Rating component",
                    style = MaterialTheme.typography.titleMedium
                )

                KitRatingBar(
                    rating = rating,
                    onRatingChange = { rating = it }
                )

                Text(
                    text = "Your rating: $rating / 5",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "ComponentKit • Built with Jetpack Compose",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
