package com.onmind.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.onmind.app.ui.theme.OnMindSpacing


@Composable
fun ThemePreviewScreen(
    darkTheme: Boolean,
    onThemeToggle: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.padding(OnMindSpacing.large),
            verticalArrangement = Arrangement.spacedBy(OnMindSpacing.medium)
        ) {
            Text(
                text = "Aufgaben",
                style = MaterialTheme.typography.headlineLarge
            )

            Text(
                text = "On Mind",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Your personal productivity space",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Card(
                shape = MaterialTheme.shapes.large
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "My Tasks",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "3 tasks remaining",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Button(onClick = {}) {
                        Text("Add Task")
                    }
                }
            }
        }
    }
}

