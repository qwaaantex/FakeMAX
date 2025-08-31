package com.qwx.MaxFake.Bars.Home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.qwx.MaxFake.Graphs.Objects.Settings
import kotlinx.coroutines.launch
import ru.oneme.app.R

@Composable
fun ErrorSnackBar(
    error: String,
    host: SnackbarHostState,
    color: Int,
    controller: NavController,
    iconError: Int, iconClose: Int, isBold: Boolean
) {
    val coroutine = rememberCoroutineScope()
    Snackbar(
        modifier = Modifier
            .fillMaxSize()
            .alpha(0.65f),
        containerColor = Color.Black
    ) {
        Log.e("MyLog", Color(color).toString())
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.15f),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxHeight()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(color)),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(enabled = false, onClick = {}) {
                    Icon(
                        tint = Color.White,
                        painter = painterResource(iconError),
                        contentDescription = null
                    )
                }
                Text(
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.fillMaxWidth(0.7f),
                    text =
                        error, textAlign = TextAlign.Center,
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
                    )
                )
                IconButton(
                    onClick = {
                    }
                ) {
                    Icon(
                        modifier = Modifier
                            .clip(CircleShape)
                            .combinedClickable(
                                onClick = {
                                    coroutine.launch {
                                        host.currentSnackbarData?.dismiss()
                                    }
                                },
                                onLongClick = {
                                    controller.navigate(Settings)
                                }
                            ),
                        tint = Color.White,
                        painter = painterResource(iconClose),
                        contentDescription = null
                    )
                }
            }
        }
    }
}