package com.sendbird.live.audioliveeventsample.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sendbird.live.audioliveeventsample.R
import com.sendbird.live.AuthenticateParams
import com.sendbird.live.SendbirdLive
import com.sendbird.live.audioliveeventsample.BaseApplication
import com.sendbird.live.audioliveeventsample.databinding.ActivitySplashBinding
import com.sendbird.live.audioliveeventsample.util.PrefManager
import com.sendbird.live.audioliveeventsample.util.showToast

class SplashActivity : AppCompatActivity() {
    private lateinit var prefManager: PrefManager
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PrefManager(this)
        (application as BaseApplication).initResultLiveData.observe(this) { event ->
            // The app can be opened again while it is still running, so the result is used more than once.
            if (event.peekContent()) {
                autoAuthenticate { isSucceed, e ->
                    if (e != null) showToast(e)
                    val intent = if (isSucceed) Intent(this, MainActivity::class.java) else Intent(this, SignInManuallyActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            } else {
                val intent = Intent(this, SignInManuallyActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun autoAuthenticate(callback: (Boolean, String?) -> Unit) {
        if (SendbirdLive.currentUser != null) {
            callback.invoke(true, null)
            return
        }

        val appId = prefManager.appId
        val userId = prefManager.userId
        if (appId == null || userId == null) {
            callback.invoke(false, null)
            return
        }

        val params = AuthenticateParams(userId, prefManager.accessToken)
        SendbirdLive.authenticate(params) { user, e ->
            if (e != null || user == null) {
                if (e?.code in refusedCredentials) {
                    prefManager.removeAll()
                    callback(false, getString(R.string.error_message_sign_in))
                } else {
                    callback(false, e?.message ?: getString(R.string.error_message_sign_in))
                }
                return@authenticate
            }
            callback.invoke(true, null)
        }
    }
}

// Expired token, deactivated or missing user, invalid token, or revoked session.
private val refusedCredentials = setOf(400109, 400300, 400301, 400302, 400310)
