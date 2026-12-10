
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.myapplication.ui.theme.AppTheme
import com.example.myapplication.ui.showcase.ComponentShowcaseScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var useDynamic by rememberSaveable {
                mutableStateOf(false)
            }

            AppTheme(
                dynamicColor = useDynamic
            ) {
                ComponentShowcaseScreen(
                    useDynamic = useDynamic,
                    onDynamicChange = {
                        useDynamic = it
                    }
                )
            }
        }
    }
}
