
package com.example.myapplication.ui.components

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.platform.LocalConfiguration
import android.content.res.Configuration
import com.example.myapplication.ui.theme.AppTheme

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.BINARY)
@Preview(name = "Light Mode", showBackground = true)
@Preview(
    name = "Dark Mode",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
annotation class ThemePreviews

@ThemePreviews
@Composable
fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton("Filled", onClick = {})
                KitButton(
                    "Tonal",
                    onClick = {},
                    style = KitButtonStyle.Tonal
                )
                KitButton(
                    "Outlined",
                    onClick = {},
                    style = KitButtonStyle.Outlined
                )
            }
        }
    }
}

@ThemePreviews
@Composable
fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitTextField(
                    value = "Juan",
                    onValueChange = {},
                    label = "Your name"
                )

                KitTextField(
                    value = "Juan",
                    onValueChange = {},
                    label = "Your name",
                    errorMessage = "Maximum 20 characters"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(Status.Pending)
                StatusChip(Status.Active)
                StatusChip(Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitCard(
                    title = "Collapsed Card",
                    subtitle = "Tap to expand",
                    expanded = false,
                    onExpandedChange = {}
                ) {
                    Text("Card details")
                }

                KitCard(
                    title = "Expanded Card",
                    subtitle = "Component details",
                    expanded = true,
                    onExpandedChange = {}
                ) {
                    Text("This is the expanded content.")
                }
            }
        }
    }
}

@ThemePreviews
@Composable
fun KitRatingBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitRatingBar(
                rating = 4,
                onRatingChange = {},
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
