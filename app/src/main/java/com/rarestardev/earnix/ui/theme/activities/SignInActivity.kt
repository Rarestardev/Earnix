package com.rarestardev.earnix.ui.theme.activities

import android.content.Intent
import android.os.Bundle
import android.util.Log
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rarestardev.earnix.R
import com.rarestardev.earnix.presentation.component.HeaderImage
import com.rarestardev.earnix.presentation.component.emailTextField
import com.rarestardev.earnix.presentation.component.passwordTextField
import com.rarestardev.earnix.security.SecurePreferences
import com.rarestardev.earnix.ui.theme.EarnixTheme
import com.rarestardev.earnix.utilities.Constants

class SignInActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EarnixTheme {
                SignInScreen()
            }
        }
    }
}

@Preview
@Composable
private fun SignInScreenPreview() {
    EarnixTheme {
        SignInScreen()
    }
}

@Composable
private fun SignInScreen() {
    val context = LocalContext.current
    val activity = LocalActivity.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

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

                email = emailTextField()
                password = passwordTextField()

                Spacer(Modifier.height(12.dp))

                TextButton(
                    onClick = {
                        if (email.isNotEmpty() && password.isNotEmpty()) {
                            Log.d(
                                Constants.EARNIX_LOG,
                                "Sign in = Email : $email , password : $password"
                            )

                            SecurePreferences(context).apply {
                                saveEmail(email)
                            }

                            val intent = Intent(context, MainActivity::class.java).apply {
                                putExtra("email", email)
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
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text(
                        text = stringResource(R.string.sign_in),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                Spacer(modifier = Modifier.height(36.dp))
            }
        }
    }
}