package com.arturojas32.repaso.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.R
import com.arturojas32.repaso.ui.theme.RaikouPurple
import com.arturojas32.repaso.ui.theme.RaikouYellow

@Composable
fun MyBadge(modifier: Modifier) {

    Badge(
        modifier = modifier,
        containerColor = RaikouYellow,
        contentColor = RaikouPurple
    ) {
        //al pedir un composable, realmente aguanta cualquier cosa, que quede bien es otra cosa
        Text(text = "+16")
    }

}

@Composable
fun MyBadgeBox(modifier: Modifier = Modifier) {

    BadgedBox(
        badge = { MyBadge(modifier) }
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_shopping_cart),
            modifier = Modifier.size(32.dp),
            contentDescription = "Shopping cart"
        )
    }
}