package ru.oneme.app

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.qwx.MaxFake.Graphs.Graph
import com.qwx.MaxFake.ui.theme.FakeMaxTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        try {
            setContent {
                FakeMaxTheme {
                    val controller = rememberNavController()
                    Graph(controller, this)
                }
            }
        } catch (e: Exception) {
            Log.d("MyLog", e.toString())
        }
    }
}