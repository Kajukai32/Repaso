package com.arturojas32.repaso.components

import android.app.Application
import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.arturojas32.repaso.R
import com.arturojas32.repaso.ui.theme.Black
import com.arturojas32.repaso.ui.theme.BulbaGreen
import com.arturojas32.repaso.ui.theme.LightGrey
import com.arturojas32.repaso.ui.theme.RaikouYellow
import com.arturojas32.repaso.ui.theme.White

@Composable
fun MyImages(modifier: Modifier) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp, alignment = Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(R.drawable.bulbasaur),

            contentDescription = "bulbasaur pixel image",
            modifier = Modifier
                .height(200.dp)
                .width(200.dp)
                .clip(shape = RoundedCornerShape(25))
//                .border(width = 2.dp, color = BulbaGreen, shape = RoundedCornerShape(25)),
                .border(
                    width = 10.dp,
                    brush = Brush.linearGradient(colors = listOf(RaikouYellow, BulbaGreen)),
                    shape = RoundedCornerShape(25)
                ),
            contentScale = ContentScale.FillBounds,

            )

        Spacer(modifier = Modifier.height(16.dp))
        AsyncImage(
            model = "https://avatars.githubusercontent.com/u/83250435?s=400&u=c26d86a45036990189646e5b519af65434082842&v=4",
            contentDescription = "Image from url",
            modifier = Modifier
                .size(200.dp)
                .clip(RoundedCornerShape(25))
                .border(
                    width = 10.dp,
                    brush = Brush.linearGradient(colors = listOf(White, LightGrey, Black)),
                    shape = RoundedCornerShape(25)
                ),
            onError = {
                Log.i(
                    "IMAGE",
                    "he ocurrido un error ${it.result.throwable.message}"
                )
            }
        )
        Spacer(modifier = Modifier.height(16.dp))

        Icon(
            painter = painterResource(R.drawable.bulbasaur),
            contentDescription = "icono de bulbasaur",
            modifier = Modifier
                .size(200.dp)
                .clip(RoundedCornerShape(25))
                .border(
                    10.dp,
                    brush = Brush.linearGradient(colors = listOf(BulbaGreen, White)),
                    shape = RoundedCornerShape(25)
                ), tint = BulbaGreen
        )

    }
}

//@Composable
//fun MyImageFromNetwork(modifier: Modifier) {
//    AsyncImage(
//        model = "https://avatars.githubusercontent.com/u/83250435?s=400&u=c26d86a45036990189646e5b519af65434082842&v=4",
//        contentDescription = "Image from url",
//        modifier = Modifier.size(300.dp)
//    )
//}


























