package com.sbz.jetpackcomposebasics._2_fundamental_concepts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.sbz.jetpackcomposebasics.R

@Composable
fun AccessStringResource() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {

        Text(text = stringResource(R.string.app_name), color = Color.White)
    }

}


@Composable
fun AccessCustomColorResource() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.orange))
    )
}

@Composable
fun AccessImageResources() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.orange)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = "Image"
        )
    }
}