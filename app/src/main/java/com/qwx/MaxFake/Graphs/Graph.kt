package com.qwx.MaxFake.Graphs

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.qwx.MaxFake.Graphs.Objects.Home
import com.qwx.MaxFake.Graphs.Objects.Settings
import com.qwx.MaxFake.Screens.Home
import com.qwx.MaxFake.Screens.Settings
import ru.oneme.app.MainActivity

@Composable
fun Graph(controller: NavHostController, activity: MainActivity) {

    NavHost(
        controller,
        startDestination = Home
    ) {
        composable<Home> {
            Home(activity, controller)
        }
        composable<Settings> {
            Settings(activity, controller)
        }
    }
}