package com.arturojas32.repaso.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.ui.theme.Black
import com.arturojas32.repaso.ui.theme.BulbaGreen
import com.arturojas32.repaso.ui.theme.Pink40
import com.arturojas32.repaso.ui.theme.RaikouPurple
import com.arturojas32.repaso.ui.theme.RaikouYellow

@Composable
fun MyCards(modifier: Modifier, onCardClick: () -> Unit) {


    val cardBrush = Brush.linearGradient(listOf(RaikouYellow, BulbaGreen, RaikouPurple))
    var containerColorSwitch by remember { mutableStateOf(true) }
    fun containerColorSwitch(): Color = if (containerColorSwitch) {
        Black
    } else {
        Pink40
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .size(110.dp),
        shape = MaterialTheme.shapes.extraLarge,
        border = BorderStroke(
            width = 4.dp,
            brush = cardBrush
        ),
        colors = CardDefaults.cardColors(containerColor = containerColorSwitch()),
        elevation = CardDefaults.cardElevation(defaultElevation = 40.dp),
        onClick = { onCardClick() },
        enabled = true
    ) {

        Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier
                    .padding(16.dp)
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(BulbaGreen)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column() {
                Row() {
                    Text(text = "Nombre ", textDecoration = TextDecoration.Underline)
                    Text(text = ":")
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(text = "Juan")
                    Spacer(modifier = Modifier.weight(1f))
                }
                Row() {
                    Text(text = "Apellido ", textDecoration = TextDecoration.Underline)
                    Text(text = ":")
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(text = "Gomez")
                    Spacer(modifier = Modifier.weight(1f))
                }

                Row() {
                    Text(text = "Legajo ", textDecoration = TextDecoration.Underline)
                    Text(text = ":")
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(text = "12345")
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun MyElevatedCard(modifier: Modifier) {

    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .size(80.dp),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.elevatedCardColors(),
        elevation = CardDefaults.elevatedCardElevation()
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) { Text(text = "Junior developer") }

    }
}

























