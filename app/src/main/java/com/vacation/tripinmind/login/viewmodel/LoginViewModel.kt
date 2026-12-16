package com.vacation.tripinmind.login.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.vacation.tripinmind.login.intent.LoginIntent
import com.vacation.tripinmind.mviapp.util.UiText
import com.vacation.tripinmind.repository.UserProfileRepository
import com.vacation.tripinmind.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val userProfileRepository: UserProfileRepository,
    private val firebaseAuth: FirebaseAuth,
    private val crashlytics: FirebaseCrashlytics
) : ViewModel() {

    private val _loginUiEvent = Channel<UiEvent>(Channel.BUFFERED)
    val loginUiEvent = _loginUiEvent.receiveAsFlow()

    fun handleIntent(loginIntent: LoginIntent) {
        when (loginIntent) {
            is LoginIntent.Login -> loginFirebase(
                email = loginIntent.email,
                password = loginIntent.password
            )
            is LoginIntent.GuestConnexion -> { loginAnonymouslyFirebase() }
        }
    }

    private fun loginAnonymouslyFirebase() {
        firebaseAuth.signInAnonymously()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    createAnonymousAccount()
                } else {
                    val errorMessage = task.exception?.localizedMessage ?: "Login anonymously failed"
                    viewModelScope.launch {
                        _loginUiEvent.send(UiEvent.ShowSnackbar(UiText.DynamicString(errorMessage)))
                    }
                }
            }
    }

    private fun loginFirebase(
        email: String,
        password: String
    ) {
        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    viewModelScope.launch {
                        _loginUiEvent.send(UiEvent.NavigateToHome)
                    }
                } else {
                    val errorMessage = task.exception?.localizedMessage ?: "Login failed"
                    viewModelScope.launch {
                        _loginUiEvent.send(UiEvent.ShowSnackbar(UiText.DynamicString(errorMessage)))
                    }
                }
            }

    }

    private fun createAnonymousAccount() {
        viewModelScope.launch {
            userProfileRepository.insertItem("anonymous", "")
                .onSuccess { userProfile ->
                    // Init Crashlytics
                    firebaseAuth.uid?.let {
                        crashlytics.setUserId(it)
                    }
                    _loginUiEvent.send(UiEvent.NavigateToHome)
                }
                .onFailure {
                    it.message?.let { message ->
                        _loginUiEvent.send(UiEvent.ShowSnackbar(UiText.DynamicString(message)))
                    }
                }
        }
    }
}