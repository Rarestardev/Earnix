package com.rarestardev.earnix.ui.activities

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rarestardev.earnix.routes.ScreenRoutes
import com.rarestardev.earnix.theme.EarnixTheme
import com.rarestardev.earnix.ui.component.CustomTopAppbar
import com.rarestardev.earnix.ui.screen.home.HomeScreen
import com.rarestardev.earnix.ui.screen.refferal.RefferalScreen
import com.rarestardev.earnix.ui.screen.task.TaskScreen
import com.rarestardev.earnix.ui.screen.wallet.WalletScreen
import com.rarestardev.earnix.viewmodel.UsersViewModel

/**
 *
 * @author Rarestardev
 *
 * start time = 2025 / 10 / 16
 *
 * powered by clean arch
 */

class MainActivity : ComponentActivity() {

    private lateinit var usersViewModel: UsersViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        usersViewModel = ViewModelProvider(this)[UsersViewModel::class.java]


        setContent {
            EarnixTheme {
                MainScreen(usersViewModel)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        usersViewModel.userData(this)
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
private fun MainScreenPreview() {
    EarnixTheme {
        MainScreen(UsersViewModel())
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
private fun MainScreen(usersViewModel: UsersViewModel) {
    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { CustomTopAppbar(usersViewModel) },
        bottomBar = { BottomNavBar(navController) }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = ScreenRoutes.Home.route,
            modifier = Modifier.padding(
                top = paddingValues.calculateTopPadding() + 12.dp,
                bottom = paddingValues.calculateBottomPadding()
            ),
            contentAlignment = Alignment.BottomCenter
        ) {
            composable(ScreenRoutes.Home.route) { HomeScreen(usersViewModel) }
            composable(ScreenRoutes.Task.route) { TaskScreen() }
            composable(ScreenRoutes.Refferal.route) { RefferalScreen(usersViewModel = usersViewModel) }
            composable(ScreenRoutes.Wallet.route) { WalletScreen() }
        }
    }
}

@Composable
private fun BottomNavBar(navController: NavHostController) {
    val items = listOf(
        ScreenRoutes.Home,
        ScreenRoutes.Task,
        ScreenRoutes.Refferal,
        ScreenRoutes.Wallet
    )

    val currentRoutes = navController.currentBackStackEntryAsState().value?.destination?.route
    BottomAppBar(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(
                    topStart = 12.dp,
                    topEnd = 12.dp
                )
            ),
        containerColor = MaterialTheme.colorScheme.surface
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = 6.dp,
                    bottom = 6.dp,
                    start = 12.dp,
                    end = 12.dp
                ),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { screen ->
                BottomNavBarItems(screen, currentRoutes, navController)
            }
        }
    }
}

@SuppressLint("ResourceType")
@Composable
private fun BottomNavBarItems(
    screen: ScreenRoutes,
    currentRoutes: String?,
    navController: NavHostController
) {

    val selection = currentRoutes == screen.route
    val color =
        if (selection) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(60.dp)
            .padding(4.dp)
            .clickable {
                if (!selection) {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            painter = painterResource(screen.iconRes),
            contentDescription = stringResource(screen.titleRes),
            modifier = Modifier.size(28.dp),
            tint = color
        )

        Text(
            text = stringResource(screen.titleRes),
            style = MaterialTheme.typography.labelSmall,
            color = color
        )
    }
}