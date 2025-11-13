package com.rarestardev.earnix.client.data

enum class SupabaseColumn(val columnName : String) {
    ID("id"),
    EMAIL("email"),
    PASSWORD("password"),
    COIN("coin"),
    INVITE("invite"),
    REFFERAL("refferal"),
    REGISTER_DATE("registerDate");

    override fun toString(): String = columnName
}