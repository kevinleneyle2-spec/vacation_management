package com.vacation.tripinmind.login.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth
import com.vacation.tripinmind.login.intent.LoginIntent
import com.vacation.tripinmind.login.viewmodel.LoginViewModel
import com.vacation.tripinmind.util.UiEvent

@Composable
fun LoginScreen(
    onHomeClick: () -> Unit,
    onSignUpClick: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.loginUiEvent.collect { event ->
            when (event) {
                is UiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(event.message.asString(context))
                }

                is UiEvent.NavigateToHome -> {
                    onHomeClick()
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LoginScreenContent(
                onLoginClick = { email, password ->
                    viewModel.handleIntent(
                        LoginIntent.Login(
                            email = email,
                            password = password
                        )
                    )
                },
                onSignUpClick = onSignUpClick,
                onGuestClick = {
                    viewModel.handleIntent(LoginIntent.GuestConnexion)
                }
            )
        }
    }
}