package com.qwx.MaxFake.Widgets.Home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.qwx.MaxFake.Data.ViewModels.Parameters
import kotlinx.coroutines.launch
import ru.oneme.app.MainActivity
import ru.oneme.app.R

@Composable
fun HomeImage(snackbarHostState: SnackbarHostState, activity: MainActivity, paddingValues: PaddingValues, viewModel: Parameters) {
    val coroutine = rememberCoroutineScope()
    LaunchedEffect(snackbarHostState) {
        coroutine.launch {
            val params = viewModel.getParams()
            val result = snackbarHostState.showSnackbar(
                params?.message ?: "Ошибка подключения, повторите попытку позже."
            )
                when (result) {
                    SnackbarResult.Dismissed -> activity.finish()
                    SnackbarResult.ActionPerformed -> activity.finish()
                }
        }
    }
    Image(
        modifier = Modifier.padding(paddingValues).fillMaxSize(),
        painter = painterResource(id = R.drawable.page),
        contentScale = ContentScale.FillBounds,
        contentDescription = null
    )
}