package com.rarestardev.earnix.client.data

enum class SupabaseTable(val tableName: String) {
    USERS("users");

    override fun toString(): String = tableName
}