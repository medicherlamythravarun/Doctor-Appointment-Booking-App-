package com.example.docapp.core.model

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.docapp.R

@Composable
fun DoctorCard(
    doctor: doctor,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .size(width = 190.dp, height = 260.dp),
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(165.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(colorResource(R.color.medicalBlueDark)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = doctor.Picture,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = doctor.Name ?: "Name",
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = doctor.Special ?: "Specialty",
                color = colorResource(R.color.gray),
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.star),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = (doctor.Rating ?: 0.0).toString(),
                    color = Color.Black,
                    fontSize = 12.sp
                )

                Spacer(Modifier.weight(1f))

                Image(
                    painter = painterResource(R.drawable.experience),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "${doctor.Experience ?: 0} Year",
                    color = Color.Black,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun DoctorRow(
    doctors: List<doctor>,
    onClick: (doctor) -> Unit
) {
    Box(Modifier.fillMaxWidth().heightIn(min = 260.dp)) {
        if (doctors.isEmpty()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            LazyRow {
                items(doctors) { doctor ->
                    DoctorCard(
                        doctor = doctor,
                        onClick = { onClick(doctor) }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DoctorCardPreview() {
    val doctor = doctor(Name = "Dr. Alaric Thorn", Special = "Cardiology", Rating = 4.5, Experience = 10)
    DoctorCard(doctor = doctor, onClick = {})
}
