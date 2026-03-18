package com.arturojas32.repaso.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.R
import com.arturojas32.repaso.data.CheckBoxState
import com.arturojas32.repaso.ui.theme.BulbaGreen
import com.arturojas32.repaso.ui.theme.LightGrey
import com.arturojas32.repaso.ui.theme.RaikouPurple
import com.arturojas32.repaso.ui.theme.RaikouYellow
import com.arturojas32.repaso.ui.theme.Red
import com.arturojas32.repaso.ui.theme.White

@Composable
fun MySwitch(modifier: Modifier) {

    var isChecked by remember { mutableStateOf(true) }
    Column(
        modifier = modifier
            .padding(12.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            12.dp,
            alignment = Alignment.CenterVertically
        )
    ) {

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Switch(
                enabled = true,
                checked = isChecked,
                onCheckedChange = { isChecked = it },
                modifier = Modifier,
                thumbContent = {
                    Icon(
                        painter = painterResource(R.drawable.hoja),
                        contentDescription = ""
                    )
                }, colors = SwitchDefaults.colors(
                    checkedThumbColor = BulbaGreen,
                    checkedIconColor = White,
                    checkedTrackColor = LightGrey,
                    uncheckedIconColor = BulbaGreen,
                    uncheckedThumbColor = RaikouYellow,
                    uncheckedTrackColor = White,
                    checkedBorderColor = BulbaGreen,
                    uncheckedBorderColor = RaikouYellow,

                    //you also have the disbled options, i mean the options that will be seen when the switch is disabled
                    disabledCheckedThumbColor = Red,
                    disabledCheckedIconColor = White,
                    disabledCheckedTrackColor = LightGrey,
                    disabledUncheckedIconColor = LightGrey,
                    disabledUncheckedThumbColor = RaikouYellow,
                    disabledUncheckedTrackColor = White,
                    disabledCheckedBorderColor = Red,
                    disabledUncheckedBorderColor = Red


                )
            )

        }
    }
}

@Composable
fun MyCheckBox(modifier: Modifier) {

    var state by remember { mutableStateOf(true) }
    Column(
        modifier = modifier
            .padding(12.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            12.dp,
            alignment = Alignment.CenterVertically
        )
    ) {

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .clickable { state = !state },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = state,
                    onCheckedChange = { state = it },
                    modifier = Modifier,
                    enabled = true,
                    colors = CheckboxDefaults.colors(
                        checkedColor = LightGrey,
                        checkmarkColor = BulbaGreen,
                        uncheckedColor = LightGrey,
                        disabledCheckedColor = Color.DarkGray,
                        disabledUncheckedColor = Color.DarkGray


                    )
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Deseo que me notifiquen acerca de promociones futuras")
            }

        }
    }
}

@Composable
fun ParentCheckBoxes(modifier: Modifier = Modifier.fillMaxSize()) {
    var state by remember {
        mutableStateOf(
            listOf(
                CheckBoxState(
                    id = "terms",
                    label = "Acepto los terminos y condiciones.",
                ), CheckBoxState(
                    id = "newsletter",
                    label = "Recibir actualizaciones y noticias",
                    ischecked = true
                )
            )
        )
    }
    Column(modifier = modifier.fillMaxSize()) {
        state.forEach { myState ->
            MyCheckBoxWithText(
                checkBoxState = myState
            ) {
                state = state.map { currentCheckBox ->
                    if (currentCheckBox.id == myState.id) {
                        myState.copy(ischecked = !myState.ischecked)
                    } else {
                        currentCheckBox
                    }
                }
            }
        }

    }
}

@Composable
fun MyCheckBoxWithText(
    modifier: Modifier = Modifier,
    checkBoxState: CheckBoxState,
    onCheckBoxChange: (CheckBoxState) -> Unit
) {


    Row(
        modifier = modifier
            .clickable { onCheckBoxChange(checkBoxState) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checkBoxState.ischecked,
            onCheckedChange = { onCheckBoxChange(checkBoxState) },
            enabled = true,
            colors = CheckboxDefaults.colors(
                checkedColor = LightGrey,
                checkmarkColor = BulbaGreen,
                uncheckedColor = LightGrey,
                disabledCheckedColor = Color.DarkGray,
                disabledUncheckedColor = Color.DarkGray


            )
        )

        Spacer(modifier = Modifier.width(8.dp))
        Text(checkBoxState.label)
    }
}

@Composable
fun TriStateCheckBox(modifier: Modifier = Modifier) {

    var parentState by remember { mutableStateOf(value = ToggleableState.Off) }
    var child1 by remember { mutableStateOf(false) }
    var child2 by remember { mutableStateOf(false) }

    LaunchedEffect(child1, child2) {

        parentState = when {
            child1 && child2 -> ToggleableState.On
            !child1 && !child2 -> ToggleableState.Off
            else -> {
                ToggleableState.Indeterminate
            }
        }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp, alignment = Alignment.CenterVertically)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TriStateCheckbox(
                state = parentState,
                onClick = {

                    val newState = parentState != ToggleableState.On
                    child1 = newState
                    child2 = child1

                }
            )
            Text(text = "ambos")
        }
        Row(
            modifier = Modifier.padding(start = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = child1,
                onCheckedChange = { child1 = it }
            )
            Text(text = "Pito 1")
        }
        Row(
            modifier = Modifier.padding(start = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = child2,
                onCheckedChange = { child2 = it }
            )
            Text(text = "Pito 2")
        }
    }
}

@Composable
fun MyRadioButton(modifier: Modifier = Modifier) {

    var rbState by rememberSaveable { mutableStateOf(true) }

    Column(modifier = modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically) {

            RadioButton(
                modifier = Modifier,
                selected = rbState,
                onClick = { rbState = false },
                colors = RadioButtonDefaults.colors(
                    selectedColor = RaikouPurple,
                    unselectedColor = RaikouYellow
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Pito")
        }
    }

}

@Composable
fun MyRadioButtonGroup(modifier: Modifier = Modifier) {

    var selectedName: String by remember { mutableStateOf("") }

    Column(modifier = modifier.fillMaxSize()) {
        MyRadioButtonComponent(name = "Artie", selectedName = selectedName) {selectedName = it }
        MyRadioButtonComponent(name = "Juan", selectedName = selectedName) {selectedName = it }
        MyRadioButtonComponent(name = "Pedro", selectedName = selectedName) {selectedName = it }
        MyRadioButtonComponent(name = "Luis", selectedName = selectedName) {selectedName = it }

    }
}

@Composable
fun MyRadioButtonComponent(name: String, selectedName: String, onItemSelected: (String) -> Unit) {

    Row(modifier = Modifier, verticalAlignment = Alignment.CenterVertically) {
        RadioButton(
            selected = name == selectedName,
            onClick = { onItemSelected(name) }
        )
        Text(text = name)
    }
}




























