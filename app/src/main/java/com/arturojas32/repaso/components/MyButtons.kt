package com.arturojas32.repaso.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.R
import com.arturojas32.repaso.ui.theme.Blue
import com.arturojas32.repaso.ui.theme.RaikouPurple
import com.arturojas32.repaso.ui.theme.RaikouYellow
import com.arturojas32.repaso.ui.theme.Red

@Composable

fun MyButtons(modifier: Modifier) {

    var value by rememberSaveable { mutableIntStateOf(0) }
    val textButtonColor = if (value % 2 != 0) {
        RaikouYellow
    } else {
        RaikouPurple
    }
    val elevatedButtonColor = if (value % 3 != 0) {
        Blue
    } else {
        Red
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, alignment = Alignment.CenterVertically)
    ) {
        Button(
            modifier = modifier.fillMaxWidth(),
            onClick = { value++ },
            enabled = value <= 6,
            shape = RoundedCornerShape(19),
            border = BorderStroke(
                if (value < 3) {
                    1.dp
                } else {
                    4.dp
                }, color = Color.Yellow
            ), colors = ButtonDefaults.buttonColors(
                containerColor = Color.DarkGray,
                disabledContentColor = Color.White,
                disabledContainerColor = Color.Red,
            )

        ) {
            Text(text = value.toString())
        }
        Button(
            modifier = modifier.fillMaxWidth(),
            onClick = { value = 0 },
            enabled = value > 6,
            shape = RoundedCornerShape(19),
            border = BorderStroke(
                if (value < 3) {
                    1.dp
                } else {
                    4.dp
                }, color = Color.Yellow
            ), colors = ButtonDefaults.buttonColors(
                containerColor = Color.DarkGray,
            )

        ) {
            Text(text = "reset")
        }

        OutlinedButton(
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Green,
                contentColor = Color.DarkGray,
                disabledContentColor = Color.LightGray,
                disabledContainerColor = RaikouYellow
            ), enabled = value < 7,
            modifier = modifier.fillMaxWidth(),
            onClick = { value++ }, shape = RoundedCornerShape(5),
            border = BorderStroke(width = 2.dp, color = Color.DarkGray)
        ) {
            Text(text = "another increaser")
        }

        TextButton(
            onClick = {
                value++
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = textButtonColor,
            ),
            enabled = true
        ) {
            Text(text = "Raikou % 2")
        }

        ElevatedButton(
            onClick = { value++ },
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = elevatedButtonColor
            )
        ) {
            Text("Raikou % 3")
        }

        FilledTonalButton(
            onClick = { value += 2 }, colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = textButtonColor
            )

        ) { Text(text = "No sirvo para una goma") }
    }

}

@Composable
fun MyFAB(onButtonClick: () -> Unit) {

    FloatingActionButton(
        onClick = { onButtonClick() }
    ) {
        Icon(painter = painterResource(R.drawable.stylus), contentDescription = null)
    }

}















