package com.ifts4.practicenavigationcompose.component.workout

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ifts4.practicenavigationcompose.component.BottomMenuOption
import com.ifts4.practicenavigationcompose.ui.theme.GreenSelected

enum class HeaderTabOption {
    ALL_EXERCISES,
    MY_EXERCISES,
    STATISTICS
}

data class HeaderTabItemModel(
    val label: String,
    val icon: ImageVector,
    val option: HeaderTabOption,
    val contentDescription: String
)

data class HeaderTabComponentParams(
    val items: List<HeaderTabItemModel>,
    val selectedOption: HeaderTabOption = HeaderTabOption.ALL_EXERCISES,
)

@Composable
fun HeaderTabComponent(
    modifier: Modifier = Modifier,
    params: HeaderTabComponentParams,
    onItemClick: (HeaderTabOption) -> Unit = {},
) {

    Box(modifier = modifier) {

        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp)
                    .background(Color.White)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Default.Filter
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(38.dp)
                    .background(Color.White)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                params.items.forEachIndexed { index, tab ->
                    HeaderTabItem(
                        item = tab,
                        isSelected = tab.option == params.selectedOption,
                        onClick = { onItemClick(tab.option) },
                        modifier = Modifier.weight(1f)
                    )

                    if (params.items.lastIndex != index) {
                        VerticalDivider(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight()
                        )
                    }
                }
            }
        }

    }


}

@Composable
fun HeaderTabItem(
    modifier: Modifier = Modifier,
    item: HeaderTabItemModel,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val textColor = if (isSelected) GreenSelected else Color.Gray

    Column(
        modifier = modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.contentDescription,
                tint = textColor,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(4.dp))

            Text(
                text = item.label,
                color = textColor,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
        }

        Spacer(modifier = Modifier.height(4.dp))
        
        // ✅ INDICADOR SIEMPRE RESERVA ESPACIO (visible o invisible)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(
                    color = if (isSelected) GreenSelected else Color.Transparent,
                    shape = RoundedCornerShape(2.dp)
                )
        )
    }
}

@Preview
@Composable
fun HeaderTabComponentPreview() {
    HeaderTabComponent(
        params = HeaderTabComponentParams(
            items = listOf(
                HeaderTabItemModel(
                    "Ejercicios",
                    Icons.Default.Person,
                    HeaderTabOption.ALL_EXERCISES,
                    ""
                ),
                HeaderTabItemModel(
                    "Mis ejercicios",
                    Icons.Default.HowToReg,
                    HeaderTabOption.MY_EXERCISES,
                    ""
                ),
                HeaderTabItemModel(
                    "Estadisticas",
                    Icons.Default.QueryStats,
                    HeaderTabOption.STATISTICS,
                    ""
                ),
            )
        )
    ) {

    }
}