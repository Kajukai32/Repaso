package com.arturojas32.repaso.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.LottieComposition
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.arturojas32.repaso.R
import com.arturojas32.repaso.ui.theme.BulbaGreen
import com.arturojas32.repaso.ui.theme.RaikouYellow
import com.arturojas32.repaso.ui.theme.Red

@Composable
fun MyProgressBar(modifier: Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            16.dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(70.dp),
            color = Red,
            strokeWidth = 7.dp,
            trackColor = RaikouYellow,
            strokeCap = StrokeCap.Butt
        )


        LinearProgressIndicator(
            modifier = modifier.fillMaxWidth(),
            color = BulbaGreen,
            trackColor = RaikouYellow,
            strokeCap = StrokeCap.Butt
        )
    }
}

@Composable
fun MyProgressAdvanceBar(modifier: Modifier) {
    var progressIndicator: Float by remember { mutableFloatStateOf(0.5f) }
    val animatedProgress by animateFloatAsState(progressIndicator)
    var showProgresssIndicator by remember { mutableStateOf(false) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            16.dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        CircularProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier.size(70.dp),
            color = Red,
            strokeWidth = 7.dp,
            trackColor = RaikouYellow,
            strokeCap = StrokeCap.Butt,
        )

        if (showProgresssIndicator) {
            LinearProgressIndicator(
                modifier = modifier.fillMaxWidth(),
                color = BulbaGreen,
                trackColor = RaikouYellow,
                strokeCap = StrokeCap.Butt,
                progress = { animatedProgress }
            )
        }
        Row() {

            Button(onClick = { progressIndicator -= 0.1f }) {
                Text(text = "<-")
            }

            Spacer(modifier = Modifier.width(25.dp))
            Button(onClick = { progressIndicator += 0.1f }) {
                Text(text = "->")
            }
        }
        Button(
            onClick = { showProgresssIndicator = !showProgresssIndicator }
        ) { Text(text = "ShowProgressIndicator") }

    }
}


@Composable
fun MyProgressAdvanceBarAnimated(modifier: Modifier) {
    val composition: LottieComposition? by rememberLottieComposition(
        spec = LottieCompositionSpec.RawRes(
            R.raw.waiting_panda
        )
    )
    var showPandaWaiting by remember { mutableStateOf(false) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            16.dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        Card(modifier = Modifier.size(300.dp)) {
            if (showPandaWaiting) {
                LottieAnimation(composition = composition, speed = 0.5f, iterations = LottieConstants.IterateForever)
            }
        }

        Button(
            onClick = { showPandaWaiting = !showPandaWaiting }
        ) { Text(text = "Pandita") }

    }
}





















