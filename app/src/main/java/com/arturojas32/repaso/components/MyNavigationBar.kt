package com.arturojas32.repaso.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.arturojas32.repaso.R
import com.arturojas32.repaso.data.NavItem
import com.arturojas32.repaso.ui.theme.Black
import com.arturojas32.repaso.ui.theme.LightGrey

@Composable
fun MyNavigationBar(modifier: Modifier = Modifier) {

    var selectedItemIndex by remember { mutableIntStateOf(0) }

    NavigationBar() {

        val navItemsList = listOf<NavItem>(
            NavItem(label = "Pito 1", icon = R.drawable.bichota_eyebrow),
            NavItem(label = "Pito 2", icon = R.drawable.pencil_1),
            NavItem(label = "Pito 3", icon = R.drawable.bed_time)
        )

        navItemsList.forEachIndexed { index, navItem ->
            Arturojas32NavItem(
                navItem = navItem,
                isSelected = index == selectedItemIndex,
                onItemSelected = {
                    selectedItemIndex = index
                })
        }
    }
}

@Composable
fun RowScope.Arturojas32NavItem(isSelected: Boolean, navItem: NavItem, onItemSelected: () -> Unit) {
    NavigationBarItem(
        selected = isSelected,
        onClick = {onItemSelected()},
        icon = {
            Icon(
                painter = painterResource(navItem.icon),
                contentDescription = null
            )
        }, label = { Text(text = navItem.label) }, alwaysShowLabel = true,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = LightGrey,
            indicatorColor = Black,
        )
    )
}
















