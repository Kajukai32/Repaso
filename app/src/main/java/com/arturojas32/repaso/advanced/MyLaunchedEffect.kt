package com.arturojas32.repaso.advanced

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun MyLaunchedEffect(modifier: Modifier = Modifier, onFinishCounter: () -> Unit) {

    var timeLeft by remember { mutableIntStateOf(10) }

    LaunchedEffect(key1 = timeLeft) {

        if (timeLeft > 0) {
            delay(timeMillis = 1000)
            timeLeft--
        } else {
            onFinishCounter()
        }

    }
    Box(modifier = Modifier.height(50.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {

        Text(
            text = if (timeLeft > 0) {
                timeLeft.toString()
            } else {
                "Explosion D:"
            }
        )
    }
}