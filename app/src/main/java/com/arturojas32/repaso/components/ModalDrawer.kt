package com.arturojas32.repaso.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.DrawerState
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.R
import com.arturojas32.repaso.data.ModalDrawerSheetOption
import com.arturojas32.repaso.ui.theme.BulbaGreen

@Composable
fun MyModalDrawer(
    drawerState: DrawerState,
    onSelectedItem: () -> Unit,
    content: @Composable () -> Unit
) {
    val sheetOptions = listOf<ModalDrawerSheetOption>(
        ModalDrawerSheetOption(
            label = "Option 1",
            icon = R.drawable.ic_sunny
        ), ModalDrawerSheetOption(
            label = "Option 2",
            icon = R.drawable.ic_favorite,
            selected = true
        )
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {

            ModalDrawerSheet(drawerShape = RoundedCornerShape(5)) {

                Spacer(modifier = Modifier.height(50.dp))
                sheetOptions.forEach { sheetOption ->
                    NavigationDrawerItem(
                        label = { Text(text = sheetOption.label) },
                        selected = sheetOption.selected,
                        onClick = { onSelectedItem() },
                        modifier = Modifier.width(250.dp),
                        icon = {
                            Icon(
                                painter = painterResource(sheetOption.icon),
                                contentDescription = null
                            )
                        },
                        shape = RoundedCornerShape(1),
                        badge = {
                            Badge{Text(text = "+99")}
                        }
                    )
                }
            }

        },
        scrimColor = BulbaGreen.copy(alpha = 0.7f),
        content = {
            content()
        }
    )
}
//ModalNavigationDrawer(
//        drawerState = drawerState,
//        drawerContent = {
//
//            ModalDrawerSheet(drawerShape = RoundedCornerShape(5)) {
//                sheetOptions.forEach { optionInTheList ->
//                    Row(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(16.dp)
//                            .clickable {
//                                onSelectedItem()
//                            }
//                    ) {
//                        Text(text = optionInTheList.label)
//                        Spacer(modifier = Modifier.weight(1f))
//                        Icon(painter = painterResource(optionInTheList.icon),
//                            contentDescription = null)
//                    }
//                    HorizontalDivider(
//                        thickness = 2.dp,
//                        color = LightGrey
//                    )
//
//                }
//            }
//
//        },
//        scrimColor = BulbaGreen,
//        content = {
//            content()
//        }
//    )
//}