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
    var status by rememberSaveable { mutableStateOf(Status.Pending) }
    var rating by rememberSaveable { mutableIntStateOf(0) }
    val dynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    Scaffold(modifier = modifier) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Component Kit", style = MaterialTheme.typography.headlineMedium)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Dynamic color", Modifier.weight(1f))
                Switch(
                    checked = useDynamic && dynamicSupported,
                    onCheckedChange = onDynamicChange,
                    enabled = dynamicSupported
                )
            }

            KitTextField(
                value = name,
                onValueChange = { name = it },
                label = "Your name",
                errorMessage = if (name.length > 20) "Maximum 20 characters" else null
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton(
                    text = "Next status",
                    onClick = {
                        status = Status.entries[(status.ordinal + 1) % Status.entries.size]
                    }
                )
                KitButton(
                    text = "Reset",
                    onClick = { status = Status.Pending },
                    style = KitButtonStyle.Outlined
                )
            }

            KitCard(
                title = "Lab 2-D",
                subtitle = "Tap to see details",
                expanded = expanded,
                onExpandedChange = { expanded = it },
                trailing = { StatusChip(status) }
            ) {
                Text("Hello, ${name.ifBlank { "student" }}! This card reads only from MaterialTheme.")
            }

            HorizontalDivider()

            Text("Rating Component", style = MaterialTheme.typography.titleMedium)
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
    }
}
