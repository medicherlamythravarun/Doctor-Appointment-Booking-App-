package com.example.docapp.core.model.viewModel.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment // Corrected import
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.docapp.R

@Composable
fun DetailHeader(
    pictureUrl: String?,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(500.dp)
            .background(colorResource(R.color.medicalBlueDark))
            .statusBarsPadding()
    ) {
        IconButton(
            onClick = onBack, // Changed 'onBack' to 'onClick'
            modifier = Modifier
                .align(Alignment.TopEnd) // Changed Alignment class
                .padding(start = 16.dp, top = 8.dp) // Fixed '==' and changed 'end' to 'start' for a back button
        ) {
            Icon(
                painter = painterResource(R.drawable.back_white),
                contentDescription = null,
                tint = Color.Unspecified
            )
        }
        AsyncImage(
            model = pictureUrl,
            null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
                .align(Alignment.TopCenter)
        )
    }
}

@Preview
@Composable
fun DetailHeaderPreview() {
    DetailHeader(pictureUrl = "https://example.com/image.jpg", onBack = {})
}