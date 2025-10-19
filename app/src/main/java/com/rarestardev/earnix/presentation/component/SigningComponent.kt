package com.rarestardev.earnix.presentation.component

import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import com.rarestardev.earnix.R
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rarestardev.earnix.ui.theme.EarnixTheme

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix | Productivity Redefined       │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */

@Preview
@Composable
private fun EmailTextFieldPreview() {
    EarnixTheme {
        emailTextField()
    }
}

@Preview
@Composable
private fun PasswordTextFieldPreview() {
    EarnixTheme {
        passwordTextField()
    }
}

@Preview
@Composable
private fun RefTextFieldPreview() {
    EarnixTheme {
        inviteFriendTextField()
    }
}

@Preview
@Composable
private fun UsernameTextFieldPreview() {
    EarnixTheme {
        usernameTextField()
    }
}

@Composable
fun usernameTextField(): String {
    var usernameState by remember { mutableStateOf("") }
    var isErrorUsername by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = usernameState,
        onValueChange = {
            usernameState = it
            isErrorUsername = it.length < 8
        },
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = TextFieldDefaults.colors(
            cursorColor = MaterialTheme.colorScheme.onPrimary,
            unfocusedContainerColor = Color.Transparent,
            focusedContainerColor = Color.Transparent
        ),
        leadingIcon = { UsernameTextFieldLeadingIcon() },
        singleLine = true,
        isError = isErrorUsername,
        maxLines = 1,
        label = { UsernameTextFieldLabel() },
        textStyle = MaterialTheme.typography.bodyMedium,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    )

    if (isErrorUsername) {
        Text(
            text = stringResource(R.string.username_invalid),
            color = Color.Red,
            style = MaterialTheme.typography.bodyMedium
        )
    }

    return if (!isErrorUsername) usernameState else ""
}

@Composable
fun emailTextField(): String {
    var emailState by remember { mutableStateOf("") }
    var isErrorEmail by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = emailState,
        onValueChange = {
            emailState = it
            isErrorEmail = !Patterns.EMAIL_ADDRESS.matcher(it).matches()
        },
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = TextFieldDefaults.colors(
            cursorColor = MaterialTheme.colorScheme.onPrimary,
            unfocusedContainerColor = Color.Transparent,
            focusedContainerColor = Color.Transparent
        ),
        leadingIcon = { EmailTextFieldLeadingIcon() },
        singleLine = true,
        isError = isErrorEmail,
        maxLines = 1,
        label = { EmailTextFieldLabel() },
        textStyle = MaterialTheme.typography.bodyMedium,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    )

    if (isErrorEmail) {
        Text(
            text = stringResource(R.string.email_is_invalid),
            color = Color.Red,
            style = MaterialTheme.typography.bodyMedium
        )
    }

    return if (!isErrorEmail) emailState else ""
}

@Composable
fun inviteFriendTextField(): String {
    var refState by remember { mutableStateOf("") }

    OutlinedTextField(
        value = refState,
        onValueChange = {
            refState = it
        },
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = TextFieldDefaults.colors(
            cursorColor = MaterialTheme.colorScheme.onPrimary,
            unfocusedContainerColor = Color.Transparent,
            focusedContainerColor = Color.Transparent
        ),
        leadingIcon = { RefTextFieldLeadingIcon() },
        singleLine = true,
        maxLines = 1,
        label = { RefTextFieldLabel() },
        textStyle = MaterialTheme.typography.bodyMedium,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
    )

    return refState.ifEmpty { "" }
}

@Composable
fun passwordTextField(): String {
    var passwordState by remember { mutableStateOf("") }
    var isErrorPassword by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = passwordState,
        onValueChange = {
            passwordState = it
            isErrorPassword = it.length < 8
        },
        modifier = Modifier
            .fillMaxWidth()
            .imePadding(),
        shape = MaterialTheme.shapes.medium,
        colors = TextFieldDefaults.colors(
            cursorColor = MaterialTheme.colorScheme.onPrimary,
            unfocusedContainerColor = Color.Transparent,
            focusedContainerColor = Color.Transparent
        ),
        leadingIcon = { PasswordTextFieldLeadingIcon() },
        singleLine = true,
        isError = isErrorPassword,
        maxLines = 1,
        label = { PasswordTextFieldLabel() },
        textStyle = MaterialTheme.typography.bodyMedium,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
    )

    if (isErrorPassword) {
        Text(
            text = stringResource(R.string.wrong_password),
            color = Color.Red,
            style = MaterialTheme.typography.bodyMedium
        )
    }

    return if (!isErrorPassword) passwordState else ""
}

@Composable
private fun EmailTextFieldLeadingIcon() {
    Icon(
        imageVector = Icons.Default.Email,
        contentDescription = "Email",
        tint = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
private fun EmailTextFieldLabel() {
    Text(
        text = stringResource(R.string.email),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(4.dp)
    )
}

@Composable
private fun PasswordTextFieldLeadingIcon() {
    Icon(
        imageVector = Icons.Default.Lock,
        contentDescription = "Password",
        tint = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
private fun PasswordTextFieldLabel() {
    Text(
        text = stringResource(R.string.password),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(4.dp)
    )
}

@Composable
private fun RefTextFieldLeadingIcon() {
    Icon(
        imageVector = Icons.Default.Person,
        contentDescription = "Invitation",
        tint = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
private fun RefTextFieldLabel() {
    Text(
        text = stringResource(R.string.invitation_code),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(4.dp)
    )
}

@Composable
private fun UsernameTextFieldLeadingIcon() {
    Icon(
        imageVector = Icons.Default.AccountCircle,
        contentDescription = "Username",
        tint = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
private fun UsernameTextFieldLabel() {
    Text(
        text = stringResource(R.string.username),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(4.dp)
    )
}

@Composable
fun HeaderImage(image: Int, contentDesc: String) {
    Image(
        painter = painterResource(image),
        contentDescription = contentDesc,
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp),
        contentScale = ContentScale.Fit,
        alignment = Alignment.Center
    )
}