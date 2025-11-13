package com.rarestardev.earnix.ui.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.rarestardev.earnix.R
import com.rarestardev.earnix.client.state.LoginState
import com.rarestardev.earnix.security.SecurePreferences
import com.rarestardev.earnix.theme.EarnixTheme
import com.rarestardev.earnix.ui.component.EmailTextField
import com.rarestardev.earnix.ui.component.HeaderImage
import com.rarestardev.earnix.ui.component.PasswordTextField
import com.rarestardev.earnix.viewmodel.UsersViewModel

class SignInActivity : ComponentActivity() {

    private lateinit var usersViewModel: UsersViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        usersViewModel = ViewModelProvider(this)[UsersViewModel::class.java]

        setContent {
            EarnixTheme {
                SignInScreen(usersViewModel)
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
private fun SignInScreenPreview() {
    EarnixTheme {
        SignInScreen(UsersViewModel())
    }
}

@Composable
private fun SignInScreen(usersViewModel: UsersViewModel) {
    val context = LocalContext.current
    val activity = LocalActivity.current
    val state = usersViewModel.loginResult

    LazyColumn(
        state = rememberLazyListState(),
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background)
    ) {
        item {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(40.dp))

                HeaderImage(
                    image = R.drawable.sign_in_poster,
                    contentDesc = stringResource(R.string.sign_in)
                )

                EmailTextField(usersViewModel)

                PasswordTextField(usersViewModel)

                Spacer(Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (usersViewModel.emailState.isNotEmpty() && usersViewModel.passwordState.isNotEmpty()) {

                            usersViewModel.loginUsers(
                                usersViewModel.emailState,
                                usersViewModel.passwordState
                            )

                            SecurePreferences(context).apply {
                                saveEmail(usersViewModel.emailState)
                            }

                            val intent = Intent(context, MainActivity::class.java).apply {
                                putExtra("email", usersViewModel.emailState)
                                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
                                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            }
                            context.startActivity(intent)
                            Toast.makeText(
                                context, context.getString(R.string.welcome_to_earnix),
                                Toast.LENGTH_LONG
                            ).show()
                            activity?.finish()
                        } else {
                            Toast.makeText(
                                context, context.getString(R.string.please_fill_the_fields),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },
                    shape = MaterialTheme.shapes.extraLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    if (state == LoginState.LOADING) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(30.dp),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    } else {
                        Text(
                            text = stringResource(R.string.sign_in),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }

                Spacer(modifier = Modifier.height(36.dp))
            }
        }
    }
}