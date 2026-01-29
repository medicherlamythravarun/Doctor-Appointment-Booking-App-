package com.example.docapp.navigation.routes

import androidx.navigation.NavController
import com.example.docapp.core.model.doctor

fun NavController.navigateToDetail(doctor: doctor){
    currentBackStackEntry?.savedStateHandle?.set("doctor",doctor)
    navigate(Screen.Detail.route)

}