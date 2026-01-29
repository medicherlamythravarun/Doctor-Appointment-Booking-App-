package com.example.docapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.docapp.core.model.viewModel.mainViewModel
import com.example.docapp.navigation.routes.AppNavGraph
import com.example.docapp.ui.theme.DocAppTheme

class MainActivity : ComponentActivity() {
    private val vm by viewModels<mainViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
               val nav = rememberNavController()
            AppNavGraph(nav = nav, vm = vm)
        }
    }
}

