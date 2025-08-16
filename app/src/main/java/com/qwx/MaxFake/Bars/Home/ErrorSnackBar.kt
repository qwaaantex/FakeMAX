package com.qwx.MaxFake.Bars.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qwx.MaxFake.ui.theme.darkPurple
import kotlinx.coroutines.launch
import ru.oneme.app.R

@Composable
fun ErrorSnackBar(error: String, host: SnackbarHostState) {
    val coroutine = rememberCoroutineScope()
    Snackbar(
        modifier = Modifier
            .fillMaxSize()
            .alpha(0.65f),
        containerColor = Color.Black
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.15f)
                .clip(RoundedCornerShape(16.dp))
                .background(darkPurple),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(enabled = false, onClick = {}) {
                Icon(
                    tint = Color.White,
                    painter = painterResource(R.drawable.baseline_signal_wifi_statusbar_connected_no_internet_4_24),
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
                    fontWeight = FontWeight.Bold,
                )
            )
            IconButton(
                onClick = {
                    coroutine.launch {
                        host.currentSnackbarData?.dismiss()
                    }
                }
            ) {
                Icon(
                    tint = Color.White,
                    imageVector = Icons.Default.Close,
                    contentDescription = null
                )
            }
        }
    }
}