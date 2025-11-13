package com.rarestardev.earnix.routes

import android.annotation.SuppressLint
import androidx.annotation.StringRes
import com.rarestardev.earnix.R

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix  | Productivity Redefined      │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */

@SuppressLint("ResourceType")
sealed class ScreenRoutes(
    val route: String,
    @StringRes val titleRes: Int,
    @StringRes val iconRes : Int
) {
    object Home : ScreenRoutes("home", R.string.home,R.drawable.home_ic)
    object Task : ScreenRoutes("task", R.string.task,R.drawable.task_ic)
    object Refferal : ScreenRoutes("refferal", R.string.refferal,R.drawable.referal_ic)
    object Wallet : ScreenRoutes("wallet", R.string.wallet,R.drawable.wallet_ic)
}