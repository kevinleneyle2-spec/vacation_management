package com.vacation.tripinmind.signup.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.vacation.tripinmind.mviapp.util.UiText
import com.vacation.tripinmind.repository.UserProfileRepository
import com.vacation.tripinmind.signup.intent.SignUpIntent
import com.vacation.tripinmind.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val userProfileRepository: UserProfileRepository,
    private val firebaseAuth: FirebaseAuth,
    private val crashlytics: FirebaseCrashlytics
) : ViewModel() {

    private val _signupUiEvent = Channel<UiEvent>(Channel.BUFFERED)
    val signupUiEvent = _signupUiEvent.receiveAsFlow()

    fun handleIntent(signUpIntent: SignUpIntent) {
        when (signUpIntent) {
            is SignUpIntent.CreateAccount -> createFirebaseAccount(
                signUpIntent.username,
                signUpIntent.email,
                signUpIntent.password
            )
        }
    }

    fun createFirebaseAccount(
        username: String,
        email: String,
        password: String
    ) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    createAccount(
                        username = username,
                        email = email
                    )
                } else {
                    val errorMessage = task.exception?.localizedMessage ?: "Sign up failed"
                    viewModelScope.launch {
                        _signupUiEvent.send(UiEvent.ShowSnackbar(UiText.DynamicString(errorMessage)))
                    }
                }
            }
    }

    private fun createAccount(
        username: String,
        email: String
    ) {
        viewModelScope.launch {
            userProfileRepository.insertItem(username, email)
                .onSuccess { userProfile ->
                    // Init Crashlytics
                    firebaseAuth.uid?.let {
                        crashlytics.setUserId(it)
                    }
                    _signupUiEvent.send(UiEvent.NavigateToHome)
                }
                .onFailure {
                    it.message?.let { message ->
                        _signupUiEvent.send(UiEvent.ShowSnackbar(UiText.DynamicString(message)))
                    }
                }
        }
    }
}