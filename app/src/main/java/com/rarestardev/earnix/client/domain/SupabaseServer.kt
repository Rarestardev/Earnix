package com.rarestardev.earnix.client.domain

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.FlowType
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.serializer.KotlinXSerializer
import kotlinx.serialization.json.Json

object SupabaseServer {

    private const val SUPABASE_URL = "https://yzdswngrvehwjwlwjadt.supabase.co"
    private const val SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Inl6ZHN3bmdydmVod2p3bHdqYWR0Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjA4NjM3NTMsImV4cCI6MjA3NjQzOTc1M30.d_nYvZrBJ1LQ15WP5UmSmPG3G5BdDbgMsqRfLVEmYjo"

    val supabase = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_KEY
    ) {
        install(Postgrest)
        install(Auth) {
            flowType = FlowType.PKCE
            scheme = "app"
            host = "supabase.com"
        }

        defaultSerializer = KotlinXSerializer(Json {
            //apply your custom config
            encodeDefaults = true
        })
    }
}