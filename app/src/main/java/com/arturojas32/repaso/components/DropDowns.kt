package com.arturojas32.repaso.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso.R
import com.arturojas32.repaso.ui.theme.BulbaGreen
import com.arturojas32.repaso.ui.theme.LightGrey
import com.arturojas32.repaso.ui.theme.RaikouPurple
import com.arturojas32.repaso.ui.theme.RaikouYellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyExposedDropDownMenu(modifier: Modifier) {
    var exposedDropDownMenuExpanded: Boolean by remember { mutableStateOf(false) }
    var languageSelection: String by remember { mutableStateOf("") }

    ExposedDropdownMenuBox(
        modifier = modifier,
        expanded = exposedDropDownMenuExpanded,
        onExpandedChange = { exposedDropDownMenuExpanded = !exposedDropDownMenuExpanded }
    ) {
        TextField(
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            readOnly = true,
            value = languageSelection,
            onValueChange = {},
            label = { Text(text = "Idioma") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(exposedDropDownMenuExpanded)}
        )
        DropdownMenu(
            expanded = exposedDropDownMenuExpanded,
            onDismissRequest = { exposedDropDownMenuExpanded = !exposedDropDownMenuExpanded },

            ) {
            DropdownMenuItem(
                text = { Text(text = "pitardium") },
                onClick = {
                    exposedDropDownMenuExpanded = false
                    languageSelection = "pitardium"
                },
                colors = MenuDefaults.itemColors(textColor = BulbaGreen),

                )
            DropdownMenuItem(
                text = { Text(text = "pitardium 1") },
                onClick = {
                    exposedDropDownMenuExpanded = false
                    languageSelection = "pitardium 1"
                }
            )
            DropdownMenuItem(
                text = { Text(text = "pitardium 2") },
                onClick = {
                    languageSelection = "pitardium 2"
                    exposedDropDownMenuExpanded = false
                }
            )
            DropdownMenuItem(

                text = { Text(text = "pitardium 2.5") },
                onClick = {
                    languageSelection = "pitardium 2.5"
                    exposedDropDownMenuExpanded = false
                }
            )
        }


    }
}

@Composable
fun MyDropDownMenu(modifier: Modifier) {
    var expanded: Boolean by remember { mutableStateOf(false) }
    Box(modifier = modifier.padding(horizontal = 18.dp)) {

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = { expanded = !expanded },
            shape = RoundedCornerShape(20),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = RaikouPurple,
                contentColor = LightGrey
            )
        ) {
            Text(text = "Display options")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            offset = DpOffset(1.dp, 5.dp)
        ) {
            DropdownMenuItem(
                text = { Text(text = "pitardium") },
                onClick = { expanded = false },
                colors = MenuDefaults.itemColors(textColor = BulbaGreen),

                )
            DropdownMenuItem(
                text = { Text(text = "pitardium 1") },
                onClick = { expanded = false }
            )
            DropdownMenuItem(
                text = { Text(text = "pitardium 2") },
                onClick = { expanded = false }
            )
            DropdownMenuItem(

                text = { Text(text = "pitardium 2.5") },
                onClick = { expanded = false }
            )
        }

    }
}


@Composable
fun MyDropDownItem(modifier: Modifier = Modifier, labeltext: String = "pito 1") {


    Column(modifier = modifier.fillMaxSize()) {

        DropdownMenuItem(
            text = { Text(labeltext) },
            onClick = {},
            leadingIcon = {
                Icon(
                    painter = painterResource(R.drawable.pencil_1),
                    contentDescription = null
                )
            },
            trailingIcon = {
                Icon(
                    painter = painterResource(R.drawable.bichota_eyebrow),
                    contentDescription = null
                )
            },
            colors = MenuDefaults.itemColors(
                leadingIconColor = RaikouYellow,
                trailingIconColor = RaikouPurple
            )
        )
    }
}