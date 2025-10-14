package com.ifts4.practicenavigationcompose.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import com.ifts4.practicenavigationcompose.ui.theme.AppTitleStyle
import com.ifts4.practicenavigationcompose.ui.theme.DarkGreen
import com.ifts4.practicenavigationcompose.ui.theme.LightGreen


@Composable
fun TitleComponent(modifier: Modifier = Modifier, textId: Int) {
    Text(
        modifier = modifier,
        text = stringResource(textId),
        style = AppTitleStyle.copy(
            brush = Brush.horizontalGradient(
                colors = listOf(
                    DarkGreen,
                    LightGreen,
                    DarkGreen
                )
            )
        )
    )
}