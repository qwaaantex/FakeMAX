package com.qwx.MaxFake.Screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowCompat
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.qwx.MaxFake.Bars.Home.ErrorSnackBar
import com.qwx.MaxFake.Widgets.HomeImage
import ru.oneme.app.MainActivity

@Composable
fun Home(activity: MainActivity) {
    val state = remember { SnackbarHostState() }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(state) {
                data ->
                ErrorSnackBar(data.visuals.message, state)
            }
        },
    ) {
        padding ->
        HomeImage(state, activity, padding)
    }
}