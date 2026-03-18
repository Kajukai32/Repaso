package com.arturojas32.repaso.components

import androidx.compose.foundation.clickable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.arturojas32.repaso.R
import com.arturojas32.repaso.ui.theme.BulbaGreen
import com.arturojas32.repaso.ui.theme.RaikouPurple

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(modifier: Modifier = Modifier, onIconNavSeleceted: () -> Unit) {
    var topBarColorState by remember { mutableStateOf(true) }
    TopAppBar(
        title = { Text(text = "TopAppBar") },
        navigationIcon = {
            Icon(
                painter = painterResource(R.drawable.arrow_back),
                contentDescription = "icono de volver a la pantalla anterior",
                modifier = Modifier.clickable(
                    onClick = {
                        topBarColorState = !topBarColorState
                        onIconNavSeleceted()
                    })
            )
        },
        actions = {
            Icon(
                painter = painterResource(R.drawable.bed_time),
                contentDescription = null
            )
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = if (topBarColorState) {
                BulbaGreen
            } else {
                RaikouPurple
            }
        )
    )
}