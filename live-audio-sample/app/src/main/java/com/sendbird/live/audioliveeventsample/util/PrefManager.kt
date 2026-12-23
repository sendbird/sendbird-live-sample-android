package com.sendbird.live.audioliveeventsample.util

import android.content.Context

private const val PREFERENCE_AUDIO_ONLY_LIVE_EVENT_SAMPLE = "sendbird_audio_only_live_event_sample_preference"
private const val PREF_KEY_APPLICATION_ID = "pref_key_application_id"
private const val PREF_KEY_USER_ID = "pref_key_user_id"
private const val PREF_KEY_ACCESS_TOKEN = "pref_key_access_token"

class PrefManager(context: Context) {
    private val preferences = context.getSharedPreferences(PREFERENCE_AUDIO_ONLY_LIVE_EVENT_SAMPLE, Context.MODE_PRIVATE)

    var appId: String?
        get() = preferences.getString(PREF_KEY_APPLICATION_ID, null)
        set(value) {
            if (value == null) {
                preferences.edit().remove(PREF_KEY_APPLICATION_ID).apply()
            } else {
                preferences.edit().putString(PREF_KEY_APPLICATION_ID, value).apply()
            }
        }

    var userId: String?
        get() = preferences.getString(PREF_KEY_USER_ID, null)
        set(value) {
            if (value == null) {
                preferences.edit().remove(PREF_KEY_USER_ID).apply()
            } else {
                preferences.edit().putString(PREF_KEY_USER_ID, value).apply()
            }
        }

    /**
     * The access token entered on the sign-in screen. The sample saves it to sign in again after the app restarts,
     * because it has no server. In production, your app must get the token of the signed-in user from your own
     * server, which issues it with the Platform API, and get a new one when it expires.
     */
    var accessToken: String?
        get() = preferences.getString(PREF_KEY_ACCESS_TOKEN, null)
        set(value) {
            if (value == null) {
                preferences.edit().remove(PREF_KEY_ACCESS_TOKEN).apply()
            } else {
                preferences.edit().putString(PREF_KEY_ACCESS_TOKEN, value).apply()
            }
        }

    fun removeAll() {
        appId = null
        userId = null
        accessToken = null
    }
}
