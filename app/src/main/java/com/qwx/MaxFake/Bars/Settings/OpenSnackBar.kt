package com.qwx.MaxFake.Bars.Settings

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qwx.MaxFake.Data.ViewModels.Parameters
import com.qwx.MaxFake.ui.theme.mainBlue
import com.qwx.MaxFake.ui.theme.secondaryBlue
import ru.oneme.app.R
import java.lang.Exception

@Composable
fun SettingsOpenSnackBar() {
    val uriHandler = LocalUriHandler.current
    val bottomPadding = WindowInsets().getBottom(LocalDensity.current).dp
    Snackbar(
        modifier = Modifier
            .fillMaxWidth(0.95f).fillMaxHeight(0.13f).padding(bottom = bottomPadding + 30.dp),
        containerColor = mainBlue,
        shape = RoundedCornerShape(16.dp),
        content = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        enabled = false,
                        onClick = {}
                    ) {
                        Icon(
                            tint = Color.White,
                            painter = painterResource(R.drawable.baseline_message_24),
                            contentDescription = null
                        )
                    }
                    Text(
                        maxLines = 1, overflow = TextOverflow.Ellipsis, text =
                            "Узнать о новых обновлениях",
                        style = TextStyle(
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    IconButton(
                        onClick = {
                            try {
                                uriHandler.openUri(Parameters.tgkUri)
                            } catch (e: Exception) {
                                Log.e("MyLog", e.message.toString())
                            }
                        }
                    ) {
                        Icon(
                            tint = Color.White,
                            imageVector = Icons.Default.KeyboardArrowRight,
                            contentDescription = null
                        )
                    }
                }
        }
    )
}