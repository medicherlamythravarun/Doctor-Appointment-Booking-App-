package com.example.docapp.navigation.routes

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.docapp.core.model.doctor
import com.example.docapp.core.model.viewModel.detail.DetailScreen

fun NavGraphBuilder.detailRoute(
    nav: NavHostController,
    onBack: () -> Unit
) {
    composable(Screen.Detail.route) {
        val context = LocalContext.current

        val prevEntry = remember(nav) { nav.previousBackStackEntry }
        val doctor = remember(prevEntry) {
            prevEntry?.savedStateHandle?.get<doctor>("doctor")
        }

        LaunchedEffect(doctor) {
            if (doctor == null) onBack()
        }

        doctor?.let { safeDoctor ->
            DetailScreen(
                item = safeDoctor,
                onBack = onBack,
                onOpenWebsite = { url ->
                    context.startActivity(
                        Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    )
                },
                onSendSms = { mobile, body ->
                    context.startActivity(
                        Intent(
                            Intent.ACTION_SENDTO,
                            Uri.parse("smsto:${mobile.trim()}")
                        ).apply {
                            putExtra("sms_body", body)
                        }
                    )
                },
                onDial = { mobile ->
                    context.startActivity(
                        Intent(
                            Intent.ACTION_DIAL,
                            Uri.parse("tel:${mobile.trim()}")
                        )
                    )
                },
                onDirection = { loc ->
                    context.startActivity(
                        Intent(Intent.ACTION_VIEW, Uri.parse(loc))
                    )
                },
                onShare = { subject, text ->
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, subject)
                        putExtra(Intent.EXTRA_TEXT, text)
                    }
                    context.startActivity(
                        Intent.createChooser(shareIntent, "Share via")
                    )
                }
            )
        } ?: Spacer(Modifier.height(1.dp))
    }
}
