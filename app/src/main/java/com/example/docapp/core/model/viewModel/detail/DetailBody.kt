package com.example.docapp.core.model.viewModel.detail

import VerticalDivider
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.docapp.R
import com.example.docapp.core.model.doctor
import com.example.docapp.core.model.viewModel.detail.components.RatingStat
import com.example.docapp.core.model.viewModel.detail.components.stateColumn

@Composable
fun DetailBody(
    item: doctor,
    onOpenWebsite: (String) -> Unit,
    onSendSms: (mobile: String, body: String) -> Unit,
    onDial: (mobile: String) -> Unit,
    onDirection: (locationUrl: String) -> Unit,
    onShare: (subject: String, text: String) -> Unit
) {
    val medicalBlueDark = colorResource(R.color.medicalBlueDark)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Spacer(Modifier.height(24.dp))

        Text(
            text = item.Name ?: "No Name",
            color = Color.Black,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Text(
            text = item.Special ?: "Specialty not listed",
            color = Color.Black,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.location),
                contentDescription = null
            )

            Spacer(Modifier.width(8.dp))

            Text(
                text = item.Address ?: "No Address available",
                color = medicalBlueDark,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            stateColumn(title = "Patients", value = item.Patients ?: "-")
            VerticalDivider(colorResource(R.color.gray))
            stateColumn(title = "Experience", value = "${item.Experience ?: 0} Years")
            VerticalDivider(colorResource(R.color.gray))

            RatingStat(
                title = "Rating",
                rating = item.Rating?.toString() ?: "-"
            )
        }
    }
}
