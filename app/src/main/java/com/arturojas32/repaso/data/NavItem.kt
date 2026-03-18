package com.arturojas32.repaso.data

import androidx.compose.ui.graphics.vector.ImageVector

data class NavItem(
    val selected : Boolean = false,
    val label :String,
    val icon : Int,

)
