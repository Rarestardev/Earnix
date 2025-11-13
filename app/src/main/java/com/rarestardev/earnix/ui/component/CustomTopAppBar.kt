package com.rarestardev.earnix.ui.component

import android.annotation.SuppressLint
import android.content.Intent
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.rarestardev.earnix.theme.EarnixTheme
import com.rarestardev.earnix.ui.activities.NotificationActivity
import com.rarestardev.earnix.ui.activities.ProfileActivity
import com.rarestardev.earnix.viewmodel.UsersViewModel

@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
private fun CustomTopAppBarPreview() {
    EarnixTheme {
        CustomTopAppbar(UsersViewModel())
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopAppbar(usersViewModel: UsersViewModel) {
    val userFlow by usersViewModel.usersData.collectAsState()

    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(60.dp)
            .background(Color.Transparent)
    ) {
        val (profileRef, usernameRef, welcomeRef, notificationRef) = createRefs()

        UserProfileNavigationIcon(
            Modifier.constrainAs(profileRef) {
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
                start.linkTo(parent.start, 12.dp)
            }
        )

        UsernameText(
            Modifier.constrainAs(usernameRef) {
                top.linkTo(profileRef.top, 4.dp)
                start.linkTo(profileRef.end, 12.dp)
            },
            userFlow?.email
        )

        WelcomeText(
            Modifier.constrainAs(welcomeRef) {
                bottom.linkTo(profileRef.bottom,4.dp)
                start.linkTo(usernameRef.start)
            }
        )

        BadgeNotification(
            Modifier.constrainAs(notificationRef) {
                top.linkTo(profileRef.top)
                bottom.linkTo(profileRef.bottom)
                end.linkTo(parent.end, 12.dp)
            }
        )
    }
}

@Composable
private fun UserProfileNavigationIcon(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val activity = LocalActivity.current

    IconButton(
        onClick = {
            val intent = Intent(context, ProfileActivity::class.java)
            activity?.startActivity(intent)
        },
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .border(
                width = 0.2.dp,
                color = MaterialTheme.colorScheme.onPrimary,
                shape = CircleShape
            )
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .fillMaxSize()
                .padding(2.dp)
                .clip(CircleShape)
        )
    }
}

@Composable
private fun UsernameText(modifier: Modifier = Modifier, email: String?) {
    val mail = email ?: ""
    val limitedText = remember(mail) {
        val word = mail.split(" ")
        val preview = word.take(25).joinToString(" ")
        if (word.size > 25) "$preview..." else preview
    }

    Text(
        text = limitedText,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = modifier
    )
}

@Composable
private fun WelcomeText(modifier: Modifier = Modifier) {
    Text(
        text = "Welcome to earnix",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = modifier
    )
}

@Composable
private fun BadgeNotification(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val activity = LocalActivity.current
    val showBadge by remember { mutableStateOf(false) }
    BadgedBox(
        badge = {
            if (showBadge) {
                Badge(
                    modifier = Modifier.size(8.dp),
                    containerColor = MaterialTheme.colorScheme.onPrimary
                )
            }
        },
        modifier = modifier
    ) {
        IconButton(
            onClick = {
                val intent = Intent(context, NotificationActivity::class.java)
                activity?.startActivity(intent)
            }
        ) {
            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = "Notification",
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}