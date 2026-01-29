package com.example.docapp.core.model.viewModel.detail.components

import VerticalDivider
import android.R.attr.value
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.docapp.R

@Composable
fun RowScope.stateColumn(title: String, value: String) {
    val black = Color.Black
    val blue = colorResource(id = R.color.medicalBlueDark)

    Column(
        modifier = Modifier
            .weight(1f)
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = title, color = black, textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Text(
            text = value,
            color = blue,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun RowScope.RatingStat(title: String, rating: String) {
    val black = Color.Black
    val blue = colorResource(id = R.color.medicalBlueDark)

    Column(
        modifier = Modifier
            .weight(1f)
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = title, color = black, textAlign = TextAlign.Center)

        Spacer(Modifier.height(8.dp))
        Text(text = rating, color = blue, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)



    }
}
@Preview
@Composable
fun stateColumnPreview(){
    Row {
        stateColumn(title = "HP", value = "100")
    }
}
@Composable
fun RowScope.RatingStat(title: String,rating: Double){
    val black = Color.Black
    val blue = colorResource(R.color.medicalBlueDark)

    Column (modifier = Modifier.weight(1f)
        .padding(horizontal = 8.dp)){
        Text(text = title, color = black, textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(painter = painterResource(R.drawable.star), contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(text = String.format("%.1f",rating), color = blue, fontWeight = FontWeight.Bold)
        }
    }
}
