package com.qwx.MaxFake.Widgets.Settings

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import com.qwx.MaxFake.Data.ViewModels.Parameters
import com.qwx.MaxFake.ui.theme.mainBlue
import ru.oneme.app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSelectMessage(viewModel: Parameters) {
    var message by remember {
        mutableStateOf<String>("")
    }

    LaunchedEffect(viewModel) {
        message = viewModel.getParams()?.message ?: ""
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text =
                "Укажите текст",
            style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = mainBlue
            )
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            textStyle = TextStyle(
                color = Color.Gray,
                fontSize = 15.5.sp
            ),
            maxLines = 1,
            modifier = Modifier
                .fillMaxWidth(0.8f),
            value = message,
            onValueChange = { text ->
                message = text
            },
            leadingIcon = {
                IconButton(
                    onClick = {
                        message = ""
                    }
                ) {
                    Icon(
                        tint = Color.Gray,
                        painter = painterResource(R.drawable.baseline_close_24),
                        contentDescription = null
                    )
                }
            },
            shape = RoundedCornerShape(16.dp),
            colors = TextFieldDefaults.colors(
                errorIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledContainerColor = Color.DarkGray,
                unfocusedContainerColor = Color.DarkGray,
                focusedContainerColor = Color.DarkGray,
                errorContainerColor = Color.DarkGray,
                cursorColor = mainBlue,
                errorCursorColor = mainBlue
            ),
            placeholder = {
                Text(
                    text = "Введите сообщение...",
                    fontSize = 15.sp, color = Color.Gray
                )
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        viewModel.saveMessage(message.toString())
                    }
                ) {
                    Icon(
                        tint = Color.Gray,
                        painter = painterResource(R.drawable.baseline_save_as_24),
                        contentDescription = null
                    )
                }
            })
    }
}