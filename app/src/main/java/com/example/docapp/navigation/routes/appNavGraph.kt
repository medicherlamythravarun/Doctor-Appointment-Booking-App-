package com.example.docapp.navigation.routes

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.docapp.core.model.viewModel.mainViewModel

@Composable
fun AppNavGraph(

    nav: NavHostController,
    vm: mainViewModel
){
    NavHost(navController = nav, startDestination = Screen.Intro.route){
        introRoute(
            onStart = {
                nav.navigate(Screen.Home.route){
                    popUpTo(Screen.Intro.route){inclusive = true}
                }
            }
        )
        homeRoute(vm = vm,
            onOpenDetail = {doctor -> nav.navigateToDetail(doctor)})
        detailRoute(
            nav = nav,
            onBack = {nav.popBackStack()}
        )

    }
}