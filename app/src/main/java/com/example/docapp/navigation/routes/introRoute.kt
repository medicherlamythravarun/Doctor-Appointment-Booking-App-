package com.example.docapp.navigation.routes

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.docapp.intro.IntroScreen

fun NavGraphBuilder.introRoute(onStart:() -> Unit){
    composable (Screen.Intro.route){
        IntroScreen(onStartClick = onStart)
    }

}