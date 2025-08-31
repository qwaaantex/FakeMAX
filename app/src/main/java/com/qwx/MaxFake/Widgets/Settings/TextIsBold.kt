package com.qwx.MaxFake.Widgets.Settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qwx.MaxFake.Data.ViewModels.Parameters
import com.qwx.MaxFake.ui.theme.Green
import com.qwx.MaxFake.ui.theme.mainBlue

@Composable
fun SettingsTextIsBold(viewModel: Parameters) {
    var boldSelected: Boolean? by remember {
        mutableStateOf<Boolean?>(null)
    }
    val shape = RoundedCornerShape(8.dp)

    LaunchedEffect(viewModel) {
        boldSelected = viewModel.getParams()?.isBold
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth(0.9f)
    ) {
        Text(
            text =
                "Выберите тип текста",
            style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = mainBlue
            )
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                shape = shape,
                colors = ButtonDefaults.textButtonColors(
                    containerColor = if (boldSelected == true) Green else mainBlue
                ),
                onClick = {
                    viewModel.saveIsBold(true)
                    boldSelected = true
                }) {
                Text(
                    "Жирный",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(20.dp))
            Button(
                shape = shape,
                colors = ButtonDefaults.textButtonColors(
                    containerColor = if (boldSelected == false) Green else mainBlue
                ),
                onClick = {
                    viewModel.saveIsBold(false)
                    boldSelected = false
                }) {
                Text("Обычный", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}