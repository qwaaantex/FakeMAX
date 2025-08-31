package com.qwx.MaxFake.Screens

import android.content.Context
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.qwx.MaxFake.Bars.Settings.SettingsOpenSnackBar
import com.qwx.MaxFake.Bars.Settings.SettingsTopAppBar
import com.qwx.MaxFake.Data.ViewModels.Parameters
import com.qwx.MaxFake.Widgets.Settings.SettingsDivider
import com.qwx.MaxFake.Widgets.Settings.SettingsSelectColor
import com.qwx.MaxFake.Widgets.Settings.SettingsSelectIconClose
import com.qwx.MaxFake.Widgets.Settings.SettingsSelectIconError
import com.qwx.MaxFake.Widgets.Settings.SettingsSelectMessage
import com.qwx.MaxFake.Widgets.Settings.SettingsTextIsBold
import com.qwx.MaxFake.ui.theme.darkPurple

@Composable
fun Settings(context: Context, controller: NavController) {
    val paddingValue = 18
    val viewModel = remember {
        Parameters(context)
    }
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(context) {
        snackbarHostState.showSnackbar("Подписываемся для поддержки разработчика")
    }
    Scaffold(
        containerColor = darkPurple,
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = {
                    SettingsOpenSnackBar()
                }
            )
        },
        topBar = {
            SettingsTopAppBar(controller, viewModel)
        }
    ) { padding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            SettingsSelectColor(viewModel)
            SettingsDivider(paddingValue)
            Spacer(modifier = Modifier.size(paddingValue.dp))
            SettingsSelectMessage(viewModel)
            SettingsDivider(paddingValue)
            Spacer(modifier = Modifier.size(paddingValue.dp))
            SettingsTextIsBold(viewModel)
            SettingsDivider(paddingValue)
            Spacer(modifier = Modifier.size(paddingValue.dp))
            SettingsSelectIconError(viewModel)
            SettingsDivider(paddingValue)
            Spacer(modifier = Modifier.size(paddingValue.dp))
            SettingsSelectIconClose(viewModel)
            SettingsDivider(paddingValue)
        }
    }
}