package com.rarestardev.earnix.ui.screen.home

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.rarestardev.earnix.R
import com.rarestardev.earnix.theme.EarnixTheme
import com.rarestardev.earnix.viewmodel.UsersViewModel
import kotlinx.coroutines.delay

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix  | Productivity Redefined      │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */

@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
private fun HomeScreenPreview() {
    EarnixTheme {
        HomeScreen(UsersViewModel())
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(usersViewModel: UsersViewModel) {
    val lazyState = rememberLazyListState()
    val user by usersViewModel.usersData.collectAsState()

    var coin by remember { mutableDoubleStateOf(0.0) }
    var userLevel by remember { mutableIntStateOf(1) }

    user?.let {
        coin = it.coin
        userLevel = it.level
    }

    LazyColumn(
        state = lazyState,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 12.dp,
                end = 12.dp
            ),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            TotalBalanceText(coin)

            Spacer(Modifier.height(16.dp))

            miningStateLayout(usersViewModel, userLevel)
        }

        item {
            IncreaseMinerReward()
        }

        item {
            Text(
                text = stringResource(R.string.top_users),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(10) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = MaterialTheme.shapes.medium
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Image(
                    painter = painterResource(characterLevel(it + 1)),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(6.dp)
                        .size(36.dp)
                )

                Text(
                    text = "user $it",
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
private fun TotalBalanceText(balance: Double) {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surface,
                MaterialTheme.shapes.medium
            )
    ) {

        val iconRef = createRef()

        Image(
            painter = painterResource(R.drawable.coin_ic),
            contentDescription = stringResource(R.string.balance),
            modifier = Modifier.constrainAs(iconRef) {
                start.linkTo(parent.start, 12.dp)
                top.linkTo(parent.top, 12.dp)
                bottom.linkTo(parent.bottom, 12.dp)
            }
        )

        Text(
            text = stringResource(R.string.balance),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.constrainAs(createRef()) {
                start.linkTo(iconRef.end, 12.dp)
                top.linkTo(iconRef.top)
                bottom.linkTo(iconRef.bottom)
            }
        )

        Text(
            text = String.format("%.7f", balance),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.constrainAs(createRef()) {
                end.linkTo(parent.end, 12.dp)
                top.linkTo(iconRef.top)
                bottom.linkTo(iconRef.bottom)
            }
        )
    }
}

@Composable
private fun miningStateLayout(usersViewModel: UsersViewModel, userLevel: Int): Double {
    var currentBalance by remember { mutableDoubleStateOf(0.0000000) }
    val increment = 0.0000100
    val minClaimCoin = 0.0050000

    var totalCoin by remember { mutableDoubleStateOf(0.0000000) }

    val minderStateColor =
        if (usersViewModel.enableMiner) MaterialTheme.colorScheme.background else Color.Red

    LaunchedEffect(Unit) {
        while (usersViewModel.enableMiner) {
            delay(1000)
            currentBalance += increment
        }
    }

    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surface,
                MaterialTheme.shapes.medium
            )
    ) {
        val (characterRef, timerRef, speedRef, miningValueRef, claimButtonRef) = createRefs()

        Box(
            Modifier
                .size(140.dp)
                .clip(CircleShape)
                .background(minderStateColor)
                .border(
                    4.dp,
                    MaterialTheme.colorScheme.onPrimary,
                    shape = CircleShape
                )
                .constrainAs(characterRef) {
                    top.linkTo(parent.top, 48.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        ) {
            Image(
                painter = painterResource(characterLevel(userLevel = userLevel)),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.FillBounds
            )
        }

        Text(
            text = "12:00:00",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .constrainAs(timerRef) {
                    top.linkTo(miningValueRef.bottom, 12.dp)
                    start.linkTo(parent.start, 12.dp)
                    end.linkTo(parent.end, 12.dp)
                }
        )

        Text(
            text = "$increment \\ s",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .constrainAs(speedRef) {
                    top.linkTo(parent.top, 16.dp)
                    end.linkTo(parent.end, 12.dp)
                }
        )

        Text(
            text = currentBalance.toString(),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .constrainAs(miningValueRef) {
                    top.linkTo(characterRef.bottom, 16.dp)
                    start.linkTo(parent.start, 12.dp)
                    end.linkTo(parent.end, 12.dp)
                }
        )

        ClaimButton(
            onClaim = {
                if (usersViewModel.enableMiner) {
                    if (currentBalance >= minClaimCoin) {
                        totalCoin += currentBalance
                        currentBalance = 0.0000000
                    }
                } else {
                    usersViewModel.updateActiveMiner(true)
                }
            },
            modifier = Modifier.constrainAs(claimButtonRef) {
                top.linkTo(timerRef.bottom, 12.dp)
                start.linkTo(parent.start, 24.dp)
                end.linkTo(parent.end, 24.dp)
                bottom.linkTo(parent.bottom, 16.dp)
                width = Dimension.fillToConstraints
            },
            usersViewModel.enableMiner
        )

        Text(
            text = "Min claim : $minClaimCoin",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .constrainAs(createRef()) {
                    top.linkTo(parent.top, 16.dp)
                    start.linkTo(parent.start, 12.dp)
                }
        )
    }

    return totalCoin
}

@Composable
private fun ClaimButton(
    onClaim: () -> Unit,
    modifier: Modifier = Modifier,
    enableMiner: Boolean,
) {
    TextButton(
        onClick = onClaim,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors().copy(
            containerColor = MaterialTheme.colorScheme.onPrimary,
            disabledContainerColor = MaterialTheme.colorScheme.background
        )
    ) {
        if (enableMiner) {
            Text(
                text = stringResource(R.string.claim),
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }else {
            Text(
                text = stringResource(R.string.start),
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun IncreaseMinerReward() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surface,
                MaterialTheme.shapes.medium
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
            val (titleRef, counterRef, increaseButtonRef) = createRefs()

            Text(
                text = "Increase Speed",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.constrainAs(titleRef) {
                    top.linkTo(parent.top, 12.dp)
                    bottom.linkTo(parent.bottom, 12.dp)
                    start.linkTo(parent.start, 12.dp)
                }
            )

            Text(
                text = "(3 / 3)",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.constrainAs(counterRef) {
                    top.linkTo(titleRef.top)
                    bottom.linkTo(titleRef.bottom)
                    end.linkTo(increaseButtonRef.start, 12.dp)
                }
            )

            TextButton(
                onClick = {},
                modifier = Modifier.constrainAs(increaseButtonRef) {
                    end.linkTo(parent.end, 12.dp)
                    top.linkTo(titleRef.top, 6.dp)
                    bottom.linkTo(titleRef.bottom, 6.dp)
                },
                colors = ButtonDefaults.buttonColors().copy(
                    containerColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.background
                ),
                shape = MaterialTheme.shapes.large
            ) {
                Text(
                    text = stringResource(R.string.increase),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }

        ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
            val (titleRef, counterRef, increaseButtonRef) = createRefs()

            Text(
                text = "Increase Time",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.constrainAs(titleRef) {
                    top.linkTo(parent.top, 12.dp)
                    bottom.linkTo(parent.bottom, 12.dp)
                    start.linkTo(parent.start, 12.dp)
                }
            )

            Text(
                text = "(3 / 3)",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.constrainAs(counterRef) {
                    top.linkTo(titleRef.top)
                    bottom.linkTo(titleRef.bottom)
                    end.linkTo(increaseButtonRef.start, 12.dp)
                }
            )

            TextButton(
                onClick = {},
                modifier = Modifier.constrainAs(increaseButtonRef) {
                    end.linkTo(parent.end, 12.dp)
                    top.linkTo(titleRef.top, 6.dp)
                    bottom.linkTo(titleRef.bottom, 6.dp)
                },
                colors = ButtonDefaults.buttonColors().copy(
                    containerColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.background
                ),
                shape = MaterialTheme.shapes.large
            ) {
                Text(
                    text = stringResource(R.string.increase),
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

private fun characterLevel(userLevel: Int): Int {
    return when (userLevel) {
        1 -> R.drawable.level_1
        2 -> R.drawable.level_2
        3 -> R.drawable.level_3
        4 -> R.drawable.level_4
        5 -> R.drawable.level_5
        6 -> R.drawable.level_6
        7 -> R.drawable.level_7
        8 -> R.drawable.level_8
        9 -> R.drawable.level_9
        10 -> R.drawable.level_10
        else -> R.drawable.level_1
    }
}