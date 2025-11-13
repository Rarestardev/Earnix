package com.rarestardev.earnix.ui.screen.refferal

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.rarestardev.earnix.R
import com.rarestardev.earnix.viewmodel.UsersViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun RefferalScreen(modifier: Modifier = Modifier,usersViewModel: UsersViewModel) {
    val userFlow by usersViewModel.usersData.collectAsState()
    var refferalCode by remember { mutableStateOf("") }

    userFlow?.let {
        refferalCode = it.refferal
    }

    Scaffold {
        Text(
            text = refferalCode
        )
    }
}