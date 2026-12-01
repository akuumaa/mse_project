package com.onmind.app

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.unit.dp
import com.onmind.app.ui.ThemePreviewScreen
import com.onmind.app.ui.theme.OnMindTheme

import androidx.compose.material3.Switch
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import com.onmind.app.ui.ThemePreviewScreen
import com.onmind.app.ui.theme.OnMindTheme

@Composable
@Preview
fun App() {
    var darkTheme by remember { mutableStateOf(false) }

    OnMindTheme(darkTheme = darkTheme) {
        ThemePreviewScreen(
            darkTheme = darkTheme,
            onThemeToggle = { darkTheme = !darkTheme }
        )
    }
}