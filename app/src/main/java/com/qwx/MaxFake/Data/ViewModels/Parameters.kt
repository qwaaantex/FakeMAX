package com.qwx.MaxFake.Data.ViewModels


import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import com.qwx.MaxFake.ui.theme.lightPurple
import ru.oneme.app.R
import kotlin.toString


class Parameters(context: Context) : ViewModel() {
    val prefs: SharedPreferences = context.getSharedPreferences("FakeMax", Context.MODE_PRIVATE)
    companion object {
        val staticColor = lightPurple.toArgb()
        val staticMessage = "Ошибка подключения, повторите попытку позже."
        val staticIconClose = R.drawable.baseline_close_24
        val staticIconError = R.drawable.baseline_signal_wifi_statusbar_connected_no_internet_4_24
        val staticIsBold = true
        val tgkUri = "https://t.me/qwxpub"
    }
    fun getParams(): Params? {
        try {
            val color = prefs.getInt("color", staticColor)
            val message = prefs.getString("message", staticMessage) ?: staticMessage
            val iconError = prefs.getInt(
                "iconError",
                staticIconError
            )
            val iconClose = prefs.getInt("iconClose", staticIconClose)
            val isBold = prefs.getBoolean("isBold", staticIsBold)
            return Params(
                color = color,
                message = message,
                iconError = iconError,
                iconClose = iconClose,
                isBold = isBold
            )
        } catch (e: Exception) {
            Log.e("MyLog", e.message.toString())
        }
        return null
    }

    fun saveColor(color: Int) {
        try {
            prefs.edit().putInt("color", color).apply()
        } catch (e: Exception) {
            Log.d("MyLog", e.message.toString())
        }
    }

    fun saveMessage(message: String) {
        try {
            prefs.edit().putString("message", message).apply()
        } catch (e: Exception) {
            Log.d("MyLog", e.message.toString())
        }
    }

    fun saveIconError(icon: Int) {
        try {
            prefs.edit().putInt("iconError", icon).apply()
        } catch (e: Exception) {
            Log.d("MyLog", e.message.toString())
        }
    }

    fun saveIconClose(icon: Int) {
        try {
            prefs.edit().putInt("iconClose", icon).apply()
        } catch (e: Exception) {
            Log.d("MyLog", e.message.toString())
        }
    }

    fun saveIsBold(isBold: Boolean) {
        try {
            prefs.edit().putBoolean("isBold", isBold).apply()
        } catch (e: Exception) {
            Log.d("MyLog", e.message.toString())
        }
    }

    fun resetAll() {
        try {
            prefs.edit().putInt("color", staticColor).apply()
            prefs.edit().putString("message", staticMessage).apply()
            prefs.edit().putInt("iconError", staticIconError).apply()
            prefs.edit().putInt("iconClose", staticIconClose).apply()
            prefs.edit().putBoolean("isBold", staticIsBold).apply()
        } catch (e: Exception) {
            Log.d("MyLog", e.message.toString())
        }
    }

}

data class Params(
    val color: Int,
    val message: String,
    val iconError: Int,
    val iconClose: Int,
    val isBold: Boolean
)