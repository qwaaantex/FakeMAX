package com.qwx.MaxFake.Widgets.Settings

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qwx.MaxFake.Constants.Colors
import com.qwx.MaxFake.Data.ViewModels.Parameters
import com.qwx.MaxFake.ui.theme.Green
import com.qwx.MaxFake.ui.theme.mainBlue

@Composable
fun SettingsSelectColor(viewModel: Parameters) {
    var colorSelected: Int? by remember {
        mutableStateOf<Int?>(null)
    }

    LaunchedEffect(viewModel) {
        colorSelected = viewModel.getParams()?.color
    }
    Column(
        modifier = Modifier.fillMaxWidth(0.8f),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text =
                "Выберите цвет фона",
            style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = mainBlue
            )
        )
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
            itemsIndexed(Colors.list_colors) { index, item ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(40.dp).background(item, CircleShape).clickable {
                        viewModel.saveColor(item.toArgb())
                        colorSelected = item.toArgb()
                    }
                ) {
                    if (colorSelected == item.toArgb()) {
                        Icon(
                            tint = Green,
                            imageVector = Icons.Default.Check,
                            contentDescription = null
                        )
                    }
                }
            }
        }
    }
}