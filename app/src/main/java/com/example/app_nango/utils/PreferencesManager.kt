package com.example.app_nango.utils

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "nango_preferences"

        // Authentication Keys
        private const val KEY_USER_TOKEN = "user_token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_REMEMBER_ME = "remember_me"

        // User Preference Keys
        private const val KEY_LANGUAGE = "language"
        private const val KEY_NOTIFICATION_BADGE = "notification_badge"
        private const val KEY_ROUTES_NOTIFICATION = "routes_notification"
        private const val KEY_REQUEST_NOTIFICATION = "request_notification"
        private const val KEY_CHAT_NOTIFICATION = "chat_notification"
    }

    // Authentication Data
    var userToken: String?
        get() = prefs.getString(KEY_USER_TOKEN, null)
        set(value) = prefs.edit().putString(KEY_USER_TOKEN, value).apply()

    var userId: String?
        get() = prefs.getString(KEY_USER_ID, null)
        set(value) = prefs.edit().putString(KEY_USER_ID, value).apply()

    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()

    var rememberMe: Boolean
        get() = prefs.getBoolean(KEY_REMEMBER_ME, false)
        set(value) = prefs.edit().putBoolean(KEY_REMEMBER_ME, value).apply()

    // Language Preference
    var language: String
        get() = prefs.getString(KEY_LANGUAGE, "English") ?: "English"
        set(value) = prefs.edit().putString(KEY_LANGUAGE, value).apply()

    // Notification Settings
    var notificationBadge: Boolean
        get() = prefs.getBoolean(KEY_NOTIFICATION_BADGE, true)
        set(value) = prefs.edit().putBoolean(KEY_NOTIFICATION_BADGE, value).apply()

    var routesNotification: Boolean
        get() = prefs.getBoolean(KEY_ROUTES_NOTIFICATION, true)
        set(value) = prefs.edit().putBoolean(KEY_ROUTES_NOTIFICATION, value).apply()

    var requestNotification: Boolean
        get() = prefs.getBoolean(KEY_REQUEST_NOTIFICATION, false)
        set(value) = prefs.edit().putBoolean(KEY_REQUEST_NOTIFICATION, value).apply()

    var chatNotification: Boolean
        get() = prefs.getBoolean(KEY_CHAT_NOTIFICATION, true)
        set(value) = prefs.edit().putBoolean(KEY_CHAT_NOTIFICATION, value).apply()

    // Logout - Clear authentication data only, keep user preferences
    fun logout() {
        prefs.edit().apply {
            remove(KEY_USER_TOKEN)
            remove(KEY_USER_ID)
            putBoolean(KEY_IS_LOGGED_IN, false)
            apply()
        }
    }

    // Clear all data (for complete reset)
    fun clearAll() {
        prefs.edit().clear().apply()
    }
}