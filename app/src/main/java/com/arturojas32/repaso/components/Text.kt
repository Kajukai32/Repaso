package com.arturojas32.repaso.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun MyTexts(innerPadding: PaddingValues) {
    val text = "pito"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = text)
        Text(text = text, color = Color.Red)
        Text(
            text = text,
            color = Color.Red,
            fontStyle = FontStyle.Italic
        )
        Text(
            text = text,
            color = Color.Red,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Thin
        )
        Text(
            text = "LetterSpacing",
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.SemiBold, letterSpacing = 5.sp,
        )
        Text(
            text = "TextDecoration",
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.SemiBold, letterSpacing = 5.sp,
            textDecoration = TextDecoration.LineThrough,

            )
        Text(
            text = "LetterSpacing",
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.SemiBold, letterSpacing = 5.sp,
            textDecoration = TextDecoration.Underline + TextDecoration.LineThrough,
            modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center
        )
        Text(
            text = "LetterSpacing,LetterSpacing,LetterSpacing,LetterSpacing,LetterSpacing,LetterSpacing,LetterSpacing,LetterSpacing,LetterSpacing,LetterSpacing,LetterSpacing,",
            maxLines = 1,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 5.sp,
            textDecoration = TextDecoration.LineThrough,
            modifier = Modifier
                .background(Color.Red)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Ellipsis
        )

    }
}
















