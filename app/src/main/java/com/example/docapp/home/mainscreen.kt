package com.example.docapp.home

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.docapp.core.model.CategoryModel
import com.example.docapp.core.model.DoctorRow
import com.example.docapp.core.model.doctor
import com.example.docapp.core.model.viewModel.mainViewModel

@Composable
fun MainScreen(
    viewModel: mainViewModel = viewModel(),
    onOpenDoctorDetail: (doctor) -> Unit
) {
    val categories by viewModel.category.observeAsState(initial = emptyList<CategoryModel>()
    )

    val doctors by viewModel.doctors.observeAsState(initial = emptyList<doctor>())

    LaunchedEffect(Unit) {
        if (categories.isEmpty()) viewModel.loadCategory()
        if (doctors.isEmpty()) viewModel.loadDoctors()
    }

    var selectedBottom by remember { mutableStateOf(0) }

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            HomeBottomBar(
                selected = selectedBottom,
                onSelect = { selectedBottom = it }
            )
        }
    ) { innerPadding ->
        LazyColumn(contentPadding = innerPadding) {

            item { HomeHeader() }
            item { Banner() }

            // ✅ CATEGORY SECTION (FIXED)
            item { SectionHeader(title = "Doctor Speciality", onSeeAll = null) }
            item {
                CategoryRow(
                    items = categories,
                    onClick = { category ->
                        // handle category click here
                        // e.g. filter doctors, log, or ignore
                    }
                )
            }

            // ✅ DOCTOR SECTION
            item { SectionHeader(title = "Top Doctors", onSeeAll = null) }
            item {
                DoctorRow(
                    doctors = doctors,
                    onClick = { doc ->
                        onOpenDoctorDetail(doc)
                    }
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    val viewModel: mainViewModel = viewModel()
    MainScreen(viewModel = viewModel, onOpenDoctorDetail = {})
}
