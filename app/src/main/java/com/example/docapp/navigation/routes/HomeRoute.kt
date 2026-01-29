package com.example.docapp.navigation.routes

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.docapp.core.model.doctor
import com.example.docapp.core.model.viewModel.mainViewModel
import com.example.docapp.home.MainScreen

fun NavGraphBuilder.homeRoute(
    vm: mainViewModel,
    onOpenDetail: (doctor) -> Unit
) {
    composable(Screen.Home.route) {
        // Explicitly specify types for empty lists
        val categories by vm.category.observeAsState(initial = emptyList<String>())
        val doctors by vm.doctors.observeAsState(initial = emptyList<doctor>())

        LaunchedEffect(Unit) {
            if (categories.isEmpty()) vm.loadCategory()
            if (doctors.isEmpty()) vm.loadDoctors()
        }

        MainScreen(
            viewModel = vm,
            onOpenDoctorDetail = onOpenDetail
        )
    }
}
