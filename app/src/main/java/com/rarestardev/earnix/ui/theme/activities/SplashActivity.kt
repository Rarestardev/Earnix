package com.rarestardev.earnix.ui.theme.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rarestardev.earnix.R
import com.rarestardev.earnix.security.SecurePreferences
import com.rarestardev.earnix.ui.theme.EarnixTheme
import kotlinx.coroutines.delay

@SuppressLint("CustomSplashScreen")
class SplashActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EarnixTheme {
                SplashScreen()
            }
        }
    }
}

@Preview
@Composable
private fun SplashScreenPreview() {
    EarnixTheme {
        SplashScreen()
    }
}

@Composable
private fun SplashScreen() {
    val context = LocalContext.current
    val securePreferences = SecurePreferences(context)
    val getUser by remember { mutableStateOf(securePreferences.getUsername()) }
    val getEmail by remember { mutableStateOf(securePreferences.getEmail()) }
    var intent: Intent

    LaunchedEffect(Unit) {

        if (getUser == null || getEmail == null) {
            delay(2500)
            intent = Intent(context, SignUpActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            context.startActivity(intent)

        } else {
            delay(2500)
            intent = Intent(context, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            context.startActivity(intent)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.earnix_ic),
            contentDescription = stringResource(R.string.title_activity_splash),
            contentScale = ContentScale.Fit,
            alpha = 0.9f,
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .border(0.4.dp, MaterialTheme.colorScheme.onPrimary, CircleShape)
        )
    }
}