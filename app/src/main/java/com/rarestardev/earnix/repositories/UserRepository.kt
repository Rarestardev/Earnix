package com.rarestardev.earnix.repositories

import android.util.Log
import com.rarestardev.earnix.client.data.SupabaseTable
import com.rarestardev.earnix.client.domain.SupabaseServer
import com.rarestardev.earnix.client.state.RegisterState
import com.rarestardev.earnix.model.User
import com.rarestardev.earnix.model.UserDto
import com.rarestardev.earnix.utilities.Constants
import io.github.jan.supabase.postgrest.postgrest

/**
 * ┌────────────────────────────────────────────┐
 * │ Developer: RareStar.dev                    │
 * │ App: Earnix  | Productivity Redefined      │
 * │ GitHub: github.com/Rarestardev             │
 * └────────────────────────────────────────────┘
 */

class UserRepository() {

    private val client = SupabaseServer.supabase

    suspend fun registerUser(user: UserDto): RegisterState {
        return try {

            val serializableUser = UserDto(
                email = user.email,
                password = user.password,
                coin = user.coin,
                invite = user.invite,
                refferal = user.refferal,
                registerDate = user.registerDate,
                level = user.level
            )
            val response = client.postgrest
                .from(SupabaseTable.USERS.tableName)
                .insert(listOf(serializableUser)) {
                    select()
                }
                .decodeSingle<User>()


            RegisterState.Success(response)


        } catch (e: Exception) {
            Log.e(Constants.EARNIX_LOG, "Error = ${e.message}")

            val message = when {
                e.message?.contains("duplicate key") == true -> "The email is duplicate."
                e.message?.contains("violates row-level security") == true -> "Failed server."
                else -> "Unspecified error."
            }

            RegisterState.Error(message)
        }
    }

    suspend fun loginUser(): List<User>? {
         return try {
            val result = client.postgrest
                .from(SupabaseTable.USERS.tableName)
                .select()
                .decodeList<User>()

             result
        } catch (e: Exception) {
            Log.e(Constants.EARNIX_LOG, e.message.toString())
            null
        }
    }

    suspend fun userData(): List<User>? {
        return try {
            val result = client.postgrest
                .from(SupabaseTable.USERS.tableName)
                .select()
                .decodeList<User>()

            result
        } catch (e: Exception) {
            Log.e(Constants.EARNIX_LOG, e.message.toString())
            null
        }
    }
}