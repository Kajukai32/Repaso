@file:OptIn(ExperimentalMaterial3Api::class)

package com.arturojas32.repaso.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.TimePickerLayoutType
import androidx.compose.material3.TimePickerState
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import com.arturojas32.repaso.R
import com.arturojas32.repaso.data.PokemonCombat
import com.arturojas32.repaso.ui.theme.Black
import com.arturojas32.repaso.ui.theme.BulbaGreen
import com.arturojas32.repaso.ui.theme.Cyan
import com.arturojas32.repaso.ui.theme.Leela
import com.arturojas32.repaso.ui.theme.LightGrey
import com.arturojas32.repaso.ui.theme.RaikouPurple
import com.arturojas32.repaso.ui.theme.Red
import com.arturojas32.repaso.ui.theme.White
import java.util.Calendar

@Composable
fun MyDialogs(modifier: Modifier = Modifier, onCloseDialog: () -> Unit) {

    AlertDialog(
        title = { Text(text = "Acción irreversible") },
        text = { Text(text = "estás seguro?") },
        onDismissRequest = { onCloseDialog() },
        dismissButton = {
            TextButton(onClick = {
                onCloseDialog()
            }) { Text(text = "volver") }
        },
        confirmButton = {
            Button(onClick = {
                onCloseDialog()
            }) { Text(text = "si, estoy seguro") }
        },
        modifier = modifier,
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_hat),
                contentDescription = "Warning irreversible action",
                modifier = Modifier.size(40.dp)
            )
        },
        shape = RoundedCornerShape(15),
        containerColor = White,
        iconContentColor = Red,
        titleContentColor = Red,
        textContentColor = Black,
        properties = DialogProperties(
            dismissOnBackPress = true,
            // si queres que el ususario haga algo si o si y
            // atraparlo hasta que haga click en alguna opcion se mueve a flase
            dismissOnClickOutside = true,
            //deshabilita las screenShot para esta pantalla, si se mueve a off la pantalla se puede mostrar
            //inclusive si se esta duplicando la pantalla del telefono en el pc no se ve, en el emulador si
            securePolicy = SecureFlagPolicy.SecureOn

        )
    )
}

@Composable
fun MyDateDialog(modifier: Modifier = Modifier, onCloseDateDialogClick: () -> Unit) {

    val datePickerStartDateMilis = Calendar.getInstance()
    datePickerStartDateMilis.add(Calendar.DAY_OF_YEAR, +1)
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = datePickerStartDateMilis.timeInMillis,
        yearRange = 2015..2030,
        initialDisplayMode = DisplayMode.Picker,
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                val filterCalendar = Calendar.getInstance().apply { timeInMillis = utcTimeMillis }
                val day = filterCalendar.get(Calendar.DAY_OF_MONTH)
                return day % 2 == 0
            }
        }
//        initialDisplayedMonthMillis = ,
//        initialDisplayMode = ,
//        selectableDates =
    )


    DatePickerDialog(
        onDismissRequest = { onCloseDateDialogClick() },
        confirmButton = {
            TextButton(onClick = {
                onCloseDateDialogClick()
                val result: Long? = datePickerState.selectedDateMillis
                if (result != null) {
                    val newCalendar: Calendar = Calendar.getInstance().apply {
                        timeInMillis = result
                    }
                    val day = newCalendar.get(Calendar.DAY_OF_MONTH)
                    val month = newCalendar.get(Calendar.MONTH) + 1
                    Log.i("fecha seleccionada", "dia $day, mes $month ")

                }
            }) {
                Text("do you agree?")
            }
        },
        colors = DatePickerDefaults.colors(
            containerColor = BulbaGreen,
            titleContentColor = RaikouPurple,
        )
    ) {
        DatePicker(state = datePickerState)
    }
}

@Composable
fun MyTimePicker(modifier: Modifier, onDismissClick: () -> Unit) {
    var showTimePicker by remember { mutableStateOf(true) }
    var timePickerState = remember {
        TimePickerState(
            initialHour = 12,
            initialMinute = 0,
            is24Hour = false
        )
    }
    Dialog(onDismissRequest = { onDismissClick() }) {
        Column(
            modifier = Modifier
                .background(RaikouPurple, shape = MaterialTheme.shapes.extraLarge)
                .padding(16.dp)
        ) {
            TimePicker(
                state = timePickerState, layoutType = TimePickerLayoutType.Vertical,
                colors = TimePickerDefaults.colors(
                    containerColor = BulbaGreen,
                    selectorColor = RaikouPurple,
                    clockDialColor = White,
                    clockDialSelectedContentColor = White,
                    periodSelectorBorderColor = White,
                    clockDialUnselectedContentColor = RaikouPurple,
                    timeSelectorSelectedContainerColor = Leela,
                    timeSelectorUnselectedContentColor = White,
                    periodSelectorSelectedContentColor = RaikouPurple,
                    periodSelectorSelectedContainerColor = LightGrey,
                )
            )
        }

    }


}

@Composable
fun MyCustomDialog(
    modifier: Modifier = Modifier,
    combat: PokemonCombat,
    showDialog: Boolean,
    onDismissDialog: () -> Unit
) {

    if (showDialog) {
        Dialog(
            onDismissRequest = { onDismissDialog() },

            ) {
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .background(Black), horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = combat.pokemonA)
                    Text(text = " vs ")
                    Text(text = combat.pokemonB)
                }
            }
        }
    }

}