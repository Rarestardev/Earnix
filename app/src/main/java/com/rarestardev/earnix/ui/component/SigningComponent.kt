package com.rarestardev.earnix.ui.component

import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import com.rarestardev.earnix.R
import com.rarestardev.earnix.viewmodel.UsersViewModel

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix | Productivity Redefined       │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */

@Composable
fun EmailTextField(usersViewModel: UsersViewModel) {
    var isErrorEmail by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = usersViewModel.emailState,
        onValueChange = {
            usersViewModel.onEmailChange(it)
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
}

@Composable
fun InviteFriendTextField(usersViewModel: UsersViewModel) {

    OutlinedTextField(
        value = usersViewModel.inviteCodeState,
        onValueChange = {
            usersViewModel.onInvitedCodeChange(it)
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
}

@Composable
fun PasswordTextField(usersViewModel: UsersViewModel){
    var isErrorPassword by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = usersViewModel.passwordState,
        onValueChange = {
            usersViewModel.onPasswordChange(it)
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