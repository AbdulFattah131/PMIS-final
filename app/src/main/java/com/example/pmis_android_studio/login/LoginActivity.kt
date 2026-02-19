package com.example.pmis_android_studio.login

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.pmis_android_studio.MainActivity
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.databinding.ActivityLoginBinding
import com.example.pmis_android_studio.services.AuthApiService
import com.example.pmis_android_studio.services.RetrofitClient
import com.example.pmis_android_studio.services.UserResponse
import com.example.pmis_android_studio.ui.screens.details.DetailsActivity
import com.example.pmis_android_studio.ui.screens.health_insights.AnalyticsActivity
import com.example.pmis_android_studio.ui.screens.home.DashboardActivity
import com.example.pmis_android_studio.ui.screens.profile.ProfileActivity
import com.example.pmis_android_studio.ui.screens.settings.SettingsActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var googleSignInClient: GoogleSignInClient
    private val RC_SIGN_IN = 9001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Google Sign-In
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)

        // Google sign-in button click
        binding.btnGoogleSignIn.setOnClickListener {
            val signInIntent = googleSignInClient.signInIntent
            startActivityForResult(signInIntent, RC_SIGN_IN)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == RC_SIGN_IN) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account = task.getResult(ApiException::class.java)!!
                firebaseAuthWithGoogle(account.idToken!!)
            } catch (e: ApiException) {
                Log.w("GoogleSignIn", "Sign-in failed: ${e.statusCode}")
            }
        }
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            R.id.menu_main -> {
                startActivity(Intent(this, MainActivity::class.java))
                true
            }
            R.id.menu_analytics -> {
                startActivity(Intent(this, AnalyticsActivity::class.java))
                true
            }
            R.id.menu_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }
            R.id.menu_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            R.id.menu_login -> {
                startActivity(Intent(this, LoginActivity::class.java))
                true
            }
            R.id.menu_details -> {
                startActivity(Intent(this, DetailsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    private fun firebaseAuthWithGoogle(idToken: String) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        FirebaseAuth.getInstance().signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val user = FirebaseAuth.getInstance().currentUser
                    Log.d("GoogleSignIn", "Firebase User: ${user?.displayName}, ${user?.email}")
                    // Send ID token to backend
                    sendTokenToBackend(idToken)
                } else {
                    Log.w("GoogleSignIn", "signInWithCredential:failure", task.exception)
                }
            }
    }

    private fun sendTokenToBackend(idToken: String) {
        val retrofit = Retrofit.Builder()
            .baseUrl("http://192.168.0.115:5000/") // your backend URL
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(AuthApiService::class.java)
        service.googleLogin(mapOf("idToken" to idToken))
            .enqueue(object : Callback<UserResponse> {
                override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                    if (response.isSuccessful) {
                        val user = response.body()
                        if (user != null) {
                            // Save user info including role
                            val sp = getSharedPreferences("user", MODE_PRIVATE)
                            sp.edit().putString("uid", user.uid)
                                .putString("name", user.name)
                                .putString("email", user.email)
                                .putString("role", user.role)
                                .apply()

                            // Navigate based on role
                            if (user.role == "admin") {
                                startActivity(Intent(this@LoginActivity, DashboardActivity::class.java))
                            } else {
                                startActivity(Intent(this@LoginActivity,
                                    DashboardActivity::class.java))
                            }
                            finish()
                        }
                    } else {
                        Toast.makeText(this@LoginActivity, "Login failed", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                    Log.e("BackendLogin", t.message ?: "Error")
                    Toast.makeText(this@LoginActivity, "Server Error", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
