package com.arturojas32.repaso.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun MyTextFieldParent(modifier: Modifier) {
    var user by remember { mutableStateOf("Speak now") }
    var password by remember { mutableStateOf("") }
    var nickname by remember { mutableStateOf("") }
    var secondPassword by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
            alignment = Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        MyUserTextField(
            user = user,
            onUserChange = { user = it }
        )
        MyPasswordTextField(
            value = password,
            onValueChange = { password = it },
            labelValue = "password"
        )
        MyNicknameTextField(
            value = nickname,
            onValueChange = { nickname = it },
            placeholder = "nickname"
        )
        UserPinTextField(
            value = secondPassword,
            onValueChange = { secondPassword = it },
            placeholder = "enter your pin"
        )
        MyOutlinedTextField(
            value = age,
            onValueChange = { age = it },
            labelValue = "delicate"
        )

    }
}

@Composable
fun MyOutlinedTextField(value: String, onValueChange: (String) -> Unit, labelValue: String) {

    OutlinedTextField(
        value = value,
        onValueChange = { onValueChange(it) },
        label = { Text(text = labelValue) })
}

@Composable
fun MyUserTextField(user: String, onUserChange: (String) -> Unit) {
    TextField(
        value = user,
        onValueChange = { onUserChange(it) },
        readOnly = user.isEmpty()

    )

}

@Composable
fun MyPasswordTextField(value: String, onValueChange: (String) -> Unit, labelValue: String) {
    TextField(
        value = value,
        onValueChange = { onValueChange(it) },
        readOnly = false,
        placeholder = {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Color.Yellow)
            )
        },
        label = { Text(text = labelValue) }

    )
}

@Composable
fun MyNicknameTextField(value: String, onValueChange: (String) -> Unit, placeholder: String) {
    TextField(
        value = value,
        onValueChange = {
            if (it.contains("pito")) {
                onValueChange(it.replace("pito", "p170"))
            } else {
                onValueChange(it)
            }
        },
        placeholder = { Text(text = placeholder) }
    )
}

@Composable
fun UserPinTextField(value: String, onValueChange: (String) -> Unit, placeholder: String) {
    var passwordHidden by remember { mutableStateOf(true) }

    TextField(
        value = value,
        singleLine = true,
        onValueChange = { onValueChange(it) },
        label = { Text(text = placeholder) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        visualTransformation = if (passwordHidden) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        }, trailingIcon = {
            Text(
                text = if (passwordHidden) {
                    "Mostrar"
                } else {
                    "Ocultar"
                }, modifier = Modifier.clickable { passwordHidden = !passwordHidden })
        }
    )
}

