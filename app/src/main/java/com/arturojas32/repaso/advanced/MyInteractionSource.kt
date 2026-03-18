package com.arturojas32.repaso.advanced

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.ui.theme.Black
import com.arturojas32.repaso.ui.theme.BulbaGreen

@Composable
fun MyInteractionSource(modifier: Modifier, onModifiedClick: () -> Unit) {

    val interaction = remember { MutableInteractionSource() }
    val isPressed by interaction.collectIsPressedAsState()

    Box(
        modifier = Modifier
            .clip(MaterialTheme.shapes.extraSmall)
            .size(150.dp)
            .clickable(interactionSource = interaction, indication = null) {
                onModifiedClick()
            }
            .background(
                color = if (isPressed) {
                    BulbaGreen
                } else {
                    Black
                }
            ), contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (isPressed) {
                "Pressed"
            } else {
                "Non pressed"
            }
        )
    }
}

