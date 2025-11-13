package com.rarestardev.earnix.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix  | Productivity Redefined      │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */


/**
 * class and use annotations to parse data from Supabase
 */
@Serializable
data class UserDto(

    @SerialName("email")
    val email: String,

    @SerialName("password")
    val password: String,

    @SerialName("coin")
    val coin: Double,

    @SerialName("invite")
    val invite: String,

    @SerialName("refferal")
    val refferal: String,

    @SerialName("register_date")
    val registerDate: String,

    @SerialName("level")
    val level: Int
)

/**
 *  expose the data in your view
 */

@Serializable
data class User(
    val id : Int,
    val email: String,
    val password: String,
    val coin: Double,
    val invite: String,
    val refferal: String,
    @SerialName("register_date")
    val registerDate: String,
    val level: Int
)