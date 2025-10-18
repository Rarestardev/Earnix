package com.rarestardev.earnix.ui.theme.activities


import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.rarestardev.earnix.R
import com.rarestardev.earnix.presentation.component.HeaderImage
import com.rarestardev.earnix.presentation.component.emailTextField
import com.rarestardev.earnix.presentation.component.passwordTextField
import com.rarestardev.earnix.security.SecurePreferences
import com.rarestardev.earnix.ui.theme.EarnixTheme

class SignUpActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EarnixTheme {
                SignUpScreen()
            }
        }
    }
}

@Preview
@Composable
private fun SignUpScreenPreview() {
    EarnixTheme {
        SignUpScreen()
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
private fun SignUpScreen() {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->

        LazyColumn (
            state = rememberLazyListState(),
            modifier = Modifier
                .padding(
                    top = paddingValues.calculateTopPadding(),
                    start = 16.dp,
                    end = 16.dp
                )
                .imePadding()
        ) {
            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Spacer(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                    )

                    HeaderImage(
                        image = R.drawable.sign_up_poster,
                        contentDesc = stringResource(R.string.sign_up)
                    )

                    email = emailTextField()
                    password = passwordTextField()

                    ConstraintLayout(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val (signInRef, signUpRef) = createRefs()

                        TextButton(
                            onClick = {
                                context.startActivity(Intent(context, SignInActivity::class.java))
                            },
                            shape = MaterialTheme.shapes.extraLarge,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent
                            ),
                            modifier = Modifier.constrainAs(signInRef) {
                                start.linkTo(parent.start)
                                top.linkTo(parent.top)
                                bottom.linkTo(parent.bottom)
                                end.linkTo(signUpRef.start, 8.dp)
                                width = Dimension.fillToConstraints
                            },
                            border = BorderStroke(0.4.dp, MaterialTheme.colorScheme.onPrimary)
                        ) {
                            Text(
                                text = stringResource(R.string.sign_in),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }

                        TextButton(
                            onClick = {
                                // sign up
                                if (email.isNotEmpty() && password.isNotEmpty()) {
                                    Log.d("EarnixLog", "Sign up = $email \t\t $password")
                                } else {
                                    Toast.makeText(context, "is empty", Toast.LENGTH_SHORT).show()
                                }
                            },
                            shape = MaterialTheme.shapes.extraLarge,
                            modifier = Modifier.constrainAs(signUpRef) {
                                top.linkTo(parent.top)
                                bottom.linkTo(parent.bottom)
                                end.linkTo(parent.end)
                                start.linkTo(signInRef.end, 8.dp)
                                width = Dimension.fillToConstraints
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text(
                                text = stringResource(R.string.sign_up),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(36.dp)
                    )
                }
            }
        }
    }

//    FinishActivityHandler()
}

@Composable
private fun FinishActivityHandler() {
    val context = LocalContext.current
    val securePreferences = SecurePreferences(context)

    BackHandler {
        securePreferences.clearAll()
        val activity = context as Activity
        activity.finish()
    }
}