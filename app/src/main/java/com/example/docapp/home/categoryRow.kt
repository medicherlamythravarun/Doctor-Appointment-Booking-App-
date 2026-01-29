package com.example.docapp.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.docapp.R
import com.example.docapp.core.model.CategoryModel
import com.example.docapp.core.model.doctor

@Composable
private fun CategoryItem(
    item: CategoryModel,
    onClick: (doctor) -> Unit
) {
    Column(
        modifier = Modifier
            .wrapContentSize()
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape)
                .background(colorResource(R.color.medicalBlueDark)),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = item.Picture,
                contentDescription = null,
                modifier = Modifier.size(30.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = item.Name ?: "",
            color = colorResource(R.color.white)
        )
    }
}

@Preview
@Composable
private fun CategoryItemPreview() {
    val item = CategoryModel(
        Id = 1,
        Name = "Category 1",
        Picture = "picture_url"
    )

    CategoryItem(
        item = item,
        onClick = {}
    )
}

@Composable
fun CategoryRow(
    items: List<CategoryModel>,
    onClick: (doctor) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 100.dp)
    ) {
        if (items.isEmpty()) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                modifier = Modifier.padding(top = 16.dp)
            ) {
                items(items) { item ->
                    CategoryItem(
                        item = item,
                        onClick = onClick
                    )
                }
            }
        }
    }
}
