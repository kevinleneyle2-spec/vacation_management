package com.vacation.tripinmind.signup.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.vacation.tripinmind.R
import com.vacation.tripinmind.ui.theme.MVIAppTheme

private const val MAX_USERNAME_LENGTH = 30
private const val MAX_EMAIL_LENGTH = 40
private const val MAX_PASSWORD_LENGTH = 30

@Composable
fun SignUpScreenContent(
    onSignUpClick: (String, String, String) -> Unit,
    onLoginClick: () -> Unit
) {
    Column {
        HeaderSection()

        ContentSection(
            onSignUpClick = onSignUpClick,
            onLoginClick = onLoginClick
        )
    }
}

@Composable
fun HeaderSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(48.dp))

        Icon(
            imageVector = Icons.Outlined.CalendarMonth,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(56.dp)
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = stringResource(R.string.signup_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = stringResource(R.string.signup_title_description),
            color = Color.Gray
        )

        Spacer(Modifier.height(36.dp))
    }
}

@Composable
fun ContentSection(
    onSignUpClick: (String, String, String) -> Unit,
    onLoginClick: () -> Unit
) {
    var usernameValue by remember { mutableStateOf("") }
    var emailValue by remember { mutableStateOf("") }
    var passwordValue by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = usernameValue,
            onValueChange = { newValue ->
                if (newValue.length <= MAX_USERNAME_LENGTH) {
                    usernameValue = newValue
                }
            },
            label = { Text(stringResource(R.string.signup_username_label)) },
            leadingIcon = {
                Icon(Icons.Outlined.Person, null)
            },
            trailingIcon = {
                if (usernameValue.isNotEmpty()) {
                    IconButton(onClick = { usernameValue = "" }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear username"
                        )
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = emailValue,
            onValueChange = { newValue ->
                if (newValue.length <= MAX_EMAIL_LENGTH) {
                    emailValue = newValue
                }
            },
            label = { Text(stringResource(R.string.signup_email_label)) },
            leadingIcon = {
                Icon(Icons.Outlined.Email, null)
            },
            trailingIcon = {
                if (emailValue.isNotEmpty()) {
                    IconButton(onClick = { emailValue = "" }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear login email"
                        )
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = passwordValue,
            onValueChange = { newValue ->
                if (newValue.length <= MAX_PASSWORD_LENGTH) {
                    passwordValue = newValue
                }
            },
            label = { Text(stringResource(R.string.signup_password_label)) },
            leadingIcon = {
                Icon(Icons.Outlined.Lock, null)
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Icon(
                        imageVector = if (passwordVisible)
                            Icons.Outlined.Visibility
                        else
                            Icons.Outlined.VisibilityOff,
                        contentDescription = "Display password"
                    )
                }
            },
            visualTransformation = if (passwordVisible)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )

        Text(
            text = stringResource(R.string.signup_password_description),
            color = Color.Gray,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(top = 8.dp, start = 4.dp)
        )

        Spacer(Modifier.height(28.dp))

        Button(
            onClick = {
                onSignUpClick(usernameValue, emailValue, passwordValue)
            },
            enabled = usernameValue.isNotBlank() &&
                    emailValue.isNotBlank() &&
                    passwordValue.length >= 8,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
            )
        ) {
            Text(stringResource(R.string.signup_sign_up_button))
        }

        Spacer(Modifier.height(24.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(stringResource(R.string.signup_already_have_account_text))
            TextButton(onClick = onLoginClick) {
                Text(
                    stringResource(R.string.signup_sign_in_text),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpScreenPreview() {
    MVIAppTheme {
        SignUpScreenContent(
            onSignUpClick = { _, _, _ -> },
            onLoginClick = {}
        )
    }
}
