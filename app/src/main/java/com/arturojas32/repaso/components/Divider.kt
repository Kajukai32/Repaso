package com.arturojas32.repaso.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MyDivider(modifier: Modifier = Modifier) {

    HorizontalDivider(
        modifier = Modifier.padding(
            horizontal = 16.dp,
            vertical = 16.dp
        )
    )
}