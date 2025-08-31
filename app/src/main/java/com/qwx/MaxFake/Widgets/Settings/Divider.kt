package com.qwx.MaxFake.Widgets.Settings

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SettingsDivider(padding: Int) {
    Spacer(modifier = Modifier.size(padding.dp))
    Divider(
        thickness = 1.5.dp,
        modifier = Modifier.fillMaxWidth(0.8f),
        color = Color.DarkGray
    )
}