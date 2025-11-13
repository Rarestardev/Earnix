package com.rarestardev.earnix.ui.activities


import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import androidx.lifecycle.ViewModelProvider
import com.rarestardev.earnix.R
import com.rarestardev.earnix.client.state.RegisterState
import com.rarestardev.earnix.model.UserDto
import com.rarestardev.earnix.security.SecurePreferences
import com.rarestardev.earnix.theme.EarnixTheme
import com.rarestardev.earnix.ui.component.EmailTextField
import com.rarestardev.earnix.ui.component.HeaderImage
import com.rarestardev.earnix.ui.component.InviteFriendTextField
import com.rarestardev.earnix.ui.component.PasswordTextField
import com.rarestardev.earnix.utilities.Constants
import com.rarestardev.earnix.viewmodel.UsersViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Suppress("UNCHECKED_CAST")
class SignUpActivity : ComponentActivity() {

    private lateinit var usersViewModel: UsersViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        usersViewModel = ViewModelProvider(this)[UsersViewModel::class.java]

        setContent {
            EarnixTheme {
                SignUpScreen(usersViewModel)
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
private fun SignUpScreenPreview() {
    EarnixTheme {
        SignUpScreen(UsersViewModel())
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
private fun SignUpScreen(usersViewModel: UsersViewModel) {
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

                EmailTextField(usersViewModel)
                PasswordTextField(usersViewModel)
                InviteFriendTextField(usersViewModel)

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
                        usersViewModel = usersViewModel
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

    BackPressHandler(context)
}

@Composable
private fun SignUpButton(
    modifier: Modifier = Modifier,
    context: Context,
    activity: Activity?,
    usersViewModel: UsersViewModel,
) {

    val scope = rememberCoroutineScope()
    val state = usersViewModel.registerState
    var loading by remember { mutableStateOf(false) }

    when (state) {
        is RegisterState.Idle -> loading = false
        is RegisterState.Loading -> loading = true
        is RegisterState.Error -> {
            loading = false
            Log.e(Constants.EARNIX_LOG, state.message)
            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
        }

        is RegisterState.Success -> {
            state.user.let {
                loading = false
                Log.d(Constants.EARNIX_LOG, "Success sign up : ${it.email}")

                SecurePreferences(context).apply {
                    saveEmail(email = it.email)
                }

                usersViewModel.onEmailChange("")
                usersViewModel.onPasswordChange("")
                usersViewModel.onInvitedCodeChange("")

                val intent = Intent(context, MainActivity::class.java).apply {
                    putExtra("email", it.email)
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
            }
        }
    }

    Button(
        onClick = {
            if (usersViewModel.emailState.isNotEmpty() && usersViewModel.passwordState.isNotEmpty()) {
                val calendar = Calendar.getInstance()
                val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val formatedDate = formatter.format(calendar.time)

                scope.launch(Dispatchers.IO) {
                    val user = UserDto(
                        email = usersViewModel.emailState,
                        password = usersViewModel.passwordState,
                        coin = 0.0200000,
                        invite = usersViewModel.inviteCodeState.ifEmpty { "0" },
                        refferal = generateTokenRefferal(),
                        registerDate = formatedDate,
                        level = 1
                    )

                    if (state == RegisterState.Idle) {
                        usersViewModel.registerUsers(user)
                    }
                }

            } else {
                Toast.makeText(
                    context,
                    context.getString(R.string.please_fill_the_fields),
                    Toast.LENGTH_SHORT
                ).show()
            }
        },
        shape = MaterialTheme.shapes.extraLarge,
        modifier = modifier.height(40.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.onPrimary
        )
    ) {
        if (!loading) {
            Text(
                text = stringResource(R.string.sign_up),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        } else {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(40.dp).padding(4.dp)
            )
        }
    }


}


private fun generateTokenRefferal(): String {
    val chars = "ABCDEFGHIJKLMNOPQRSTUSWXYZabcdefghijklmnopqrstuswxyz0123456789"
    return (1..8)
        .map { chars.random() }
        .joinToString("")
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

@Composable
private fun BackPressHandler(context: Context) {
    BackHandler {
        SecurePreferences(context).apply {
            clearAll()
        }
    }
}