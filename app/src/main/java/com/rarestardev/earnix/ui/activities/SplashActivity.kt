package com.rarestardev.earnix.ui.activities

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
import com.rarestardev.earnix.theme.EarnixTheme
import kotlinx.coroutines.delay

@SuppressLint("CustomSplashScreen")
class SplashActivity : ComponentActivity() {

    private lateinit var securePreferences: SecurePreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        securePreferences = SecurePreferences(this)

        setContent {
            EarnixTheme {
                SplashScreen(securePreferences)
            }
        }
    }
}

@Preview
@Composable
private fun SplashScreenPreview() {
    EarnixTheme {
        SplashScreen(SecurePreferences(LocalContext.current))
    }
}

@Composable
private fun SplashScreen(securePreferences: SecurePreferences) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {

        if (securePreferences.getEmail() == null){
            delay(2500)
            val intent = Intent(context, SignUpActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            context.startActivity(intent)
        }

        securePreferences.getEmail()?.let {
            if (it.isEmpty()) {
                delay(2500)
                val intent = Intent(context, SignUpActivity::class.java).apply {
                    addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
                }

                context.startActivity(intent)
            } else {
                delay(2500)

                val intent = Intent(context, MainActivity::class.java).apply {
                    putExtra("email", it)
                    addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
                }

                context.startActivity(intent)
            }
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