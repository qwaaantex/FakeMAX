package com.qwx.MaxFake.Screens

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.navigation.NavController
import com.qwx.MaxFake.Bars.Home.ErrorSnackBar
import com.qwx.MaxFake.Data.ViewModels.Parameters
import com.qwx.MaxFake.Data.ViewModels.Params
import com.qwx.MaxFake.Widgets.Home.HomeImage
import com.qwx.MaxFake.ui.theme.darkPurple
import ru.oneme.app.MainActivity
import ru.oneme.app.R

@Composable
fun Home(activity: MainActivity, controller: NavController) {
    val state = remember { SnackbarHostState() }
    var params = remember {
        mutableStateOf<Params?>(null)
    }
    val viewModel = remember {
        Parameters(activity)
    }
    LaunchedEffect(activity.applicationContext) {
        params.value = viewModel.getParams()
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(state) { data ->
                ErrorSnackBar(
                    data.visuals.message,
                    state,
                    params.value?.color ?: darkPurple.toArgb(),
                    controller,
                    params.value?.iconError ?: R.drawable.baseline_signal_wifi_statusbar_connected_no_internet_4_24,
                    params.value?.iconClose ?: R.drawable.baseline_close_24,
                    params.value?.isBold != false,
                )
            }
        },
    ) { padding ->
        HomeImage(state, activity, padding, viewModel)
    }
}