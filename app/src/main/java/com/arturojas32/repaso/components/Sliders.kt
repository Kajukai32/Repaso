package com.arturojas32.repaso.components

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.RangeSliderState
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.R
import com.arturojas32.repaso.ui.theme.BulbaGreen
import com.arturojas32.repaso.ui.theme.RaikouPurple
import com.arturojas32.repaso.ui.theme.RaikouYellow

@Composable
fun Sliders(modifier: Modifier = Modifier) {

    var sliderState by remember { mutableStateOf(0f) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(29.dp)
    ) {

        Slider(
            value = sliderState,
            onValueChange = { sliderState = it },
            colors = SliderDefaults.colors(
                activeTickColor = RaikouYellow,
                thumbColor = BulbaGreen,
                activeTrackColor = RaikouPurple,
                inactiveTrackColor = BulbaGreen
            )
        )
        Text(text = sliderState.toString())

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MySliderAdvance(modifier: Modifier = Modifier) {

    var msg by rememberSaveable { mutableStateOf("D:") }
    val sliderState = remember {
        SliderState(
            value = 0f,
            valueRange = 0f..100f,
            steps = 9,
            onValueChangeFinished = { msg = ":D" }
        )
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(40.dp)
    ) {

        Slider(
            state = sliderState,
            colors = SliderDefaults.colors(
                activeTickColor = RaikouYellow,
                thumbColor = BulbaGreen,
                activeTrackColor = RaikouPurple,
                inactiveTrackColor = BulbaGreen
            ),
            thumb = {
                Icon(
                    painter = painterResource(R.drawable.bulbasaur),
                    contentDescription = "bulba Icon",
                    modifier = Modifier.size(20.dp)
                )
            }
        )
        Text(text = sliderState.value.toString())

        if (sliderState.value == 50f) {
            Text(text = msg)
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyRangeSlider(modifier: Modifier = Modifier) {

    val state = remember {
        RangeSliderState(
            activeRangeStart = 3f,
            activeRangeEnd = 6f,
            valueRange = 0f..19f
        )
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 30.dp)
    ) {

        RangeSlider(
            state = state,
            colors = SliderDefaults.colors(
                activeTickColor = RaikouYellow,
                thumbColor = BulbaGreen,
                activeTrackColor = RaikouPurple,
                inactiveTrackColor = BulbaGreen
            ),
            startThumb = { sliderStateStart ->
                Box(
                    Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(BulbaGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "%.1f".format(sliderStateStart.activeRangeStart)
//                        text = String.format("%1f", sliderStateStart.activeRangeStart)
                    )
                }
            },

            endThumb = { sliderStateEnd ->
                Box(
                    Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(RaikouPurple),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "%.1f".format(sliderStateEnd.activeRangeEnd)
//                        text = String.format("%1f", sliderStateEnd.activeRangeEnd)
                    )
                }
            }
        )
    }
}