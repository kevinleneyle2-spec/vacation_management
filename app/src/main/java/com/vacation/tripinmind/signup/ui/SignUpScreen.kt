package com.vacation.tripinmind.signup.ui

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
import com.vacation.tripinmind.signup.intent.SignUpIntent
import com.vacation.tripinmind.signup.viewmodel.SignUpViewModel
import com.vacation.tripinmind.util.UiEvent

@Composable
fun SignUpScreen(
    onHomeClick: () -> Unit,
    onLoginClick: () -> Unit,
    viewModel: SignUpViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.signupUiEvent.collect { event ->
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
            SignUpScreenContent(
                onSignUpClick = { username, email, password ->
                    viewModel.handleIntent(SignUpIntent.CreateAccount(
                        username = username,
                        email = email,
                        password = password
                    ))
                },
                onLoginClick = onLoginClick
            )
        }
    }
}