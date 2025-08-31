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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qwx.MaxFake.Constants.Icons
import com.qwx.MaxFake.Data.ViewModels.Parameters
import com.qwx.MaxFake.ui.theme.Green
import com.qwx.MaxFake.ui.theme.darkPurple
import com.qwx.MaxFake.ui.theme.mainBlue

@Composable
fun SettingsSelectIconClose(viewModel: Parameters) {
    var iconSelected: Int? by remember {
        mutableStateOf<Int?>(null)
    }

    LaunchedEffect(viewModel) {
        iconSelected = viewModel.getParams()?.iconClose
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text =
                "Выберите иконку",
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
            itemsIndexed(Icons.list_close_icon) { index, item ->
                val animatedColor by animateColorAsState(
                    targetValue = if (item == iconSelected) Green else mainBlue
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .background(animatedColor, CircleShape)
                ) {
                    Icon(
                        modifier = Modifier
                            .padding(10.dp)
                            .clickable {
                                viewModel.saveIconClose(item)
                                iconSelected = item
                            },
                        tint = Color.White,
                        painter = painterResource(item),
                        contentDescription = "Иконка закрытия"
                    )
                }
            }
        }
    }
}