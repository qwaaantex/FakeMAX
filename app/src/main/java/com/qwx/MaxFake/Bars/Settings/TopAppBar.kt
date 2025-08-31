package com.qwx.MaxFake.Bars.Settings

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.qwx.MaxFake.Data.ViewModels.Parameters
import com.qwx.MaxFake.ui.theme.darkPurple
import com.qwx.MaxFake.ui.theme.mainBlue
import ru.oneme.app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsTopAppBar(controller: NavController, viewModel: Parameters) {

    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = darkPurple
        ),
        title = {
            Text(
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                text = "tgk: @qwxpub",
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = mainBlue
                )
            )
        },
        actions = {
            IconButton(onClick = {
                viewModel.resetAll()
                controller.popBackStack()
            }) {
                Icon(
                    tint = mainBlue,
                    painter = painterResource(R.drawable.baseline_restart_alt_24),
                    contentDescription = "Сбросить"
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = {
                controller.popBackStack()
            }) {
                Icon(
                    tint = mainBlue, imageVector =
                        Icons.Default.KeyboardArrowLeft, contentDescription = "Назад"
                )
            }
        }
    )
}