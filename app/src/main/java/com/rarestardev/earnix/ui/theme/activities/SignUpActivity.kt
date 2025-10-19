package com.rarestardev.earnix.ui.theme.activities


import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import com.rarestardev.earnix.presentation.component.inviteFriendTextField
import com.rarestardev.earnix.presentation.component.passwordTextField
import com.rarestardev.earnix.presentation.component.usernameTextField
import com.rarestardev.earnix.security.SecurePreferences
import com.rarestardev.earnix.ui.theme.EarnixTheme
import com.rarestardev.earnix.utilities.Constants
import kotlin.text.ifEmpty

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

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var invitationCode by remember { mutableStateOf("") }
    val context = LocalContext.current
    val activity = LocalActivity.current

    LazyColumn(
        state = rememberLazyListState(),
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .imePadding()
    ) {
        item {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                )

                HeaderImage(
                    image = R.drawable.sign_up_poster,
                    contentDesc = stringResource(R.string.sign_up)
                )

                username = usernameTextField()
                email = emailTextField()
                password = passwordTextField()
                invitationCode = inviteFriendTextField()

                Spacer(Modifier.height(12.dp))

                ConstraintLayout(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val (signInRef, signUpRef) = createRefs()

                    SignInButton(
                        activity = activity,
                        modifier = Modifier.constrainAs(signInRef) {
                            start.linkTo(parent.start)
                            top.linkTo(parent.top)
                            bottom.linkTo(parent.bottom)
                            end.linkTo(signUpRef.start, 8.dp)
                            width = Dimension.fillToConstraints
                        }
                    )

                    SignUpButton(
                        modifier = Modifier.constrainAs(signUpRef) {
                            top.linkTo(parent.top)
                            bottom.linkTo(parent.bottom)
                            end.linkTo(parent.end)
                            start.linkTo(signInRef.end, 8.dp)
                            width = Dimension.fillToConstraints
                        },
                        context = context,
                        activity = activity,
                        username = username,
                        email = email,
                        invitationCode = invitationCode,
                        password = password
                    )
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

@Composable
private fun SignUpButton(
    modifier: Modifier = Modifier,
    context: Context,
    activity: Activity?,
    username: String,
    email: String,
    invitationCode: String,
    password : String
) {
    TextButton(
        onClick = {
            // sign up
            if (username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                Log.d(
                    Constants.EARNIX_LOG,
                    "Sign up = username : $username ,email : $email \t ,pass :  $password \t ,ref : ${invitationCode.ifEmpty { "null" }}"
                )

                SecurePreferences(context).apply {
                    saveEmail(email = email)
                }

                val intent = Intent(context, MainActivity::class.java).apply {
                    putExtra("email", email)
                    addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
                Toast.makeText(
                    context,
                    context.getString(R.string.welcome_to_earnix),
                    Toast.LENGTH_SHORT
                ).show()

                activity?.finish()
            } else {
                Toast.makeText(
                    context,
                    context.getString(R.string.please_fill_the_fields),
                    Toast.LENGTH_SHORT
                ).show()
            }
        },
        shape = MaterialTheme.shapes.extraLarge,
        modifier = modifier,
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

@Composable
private fun SignInButton(modifier: Modifier = Modifier, activity: Activity?) {
    TextButton(
        onClick = {
            activity?.startActivity(Intent(activity.baseContext, SignInActivity::class.java))
        },
        shape = MaterialTheme.shapes.extraLarge,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        modifier = modifier,
        border = BorderStroke(0.4.dp, MaterialTheme.colorScheme.onPrimary)
    ) {
        Text(
            text = stringResource(R.string.sign_in),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}