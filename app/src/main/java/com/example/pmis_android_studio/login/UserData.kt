package com.example.pmis_android_studio.login

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class UserData {

    fun saveUserToFirestore() {
        val user = FirebaseAuth.getInstance().currentUser

        if (user != null) {
            val db = FirebaseFirestore.getInstance()

            val userMap = hashMapOf(
                "name" to user.displayName,
                "email" to user.email,
                "uid" to user.uid
            )

            db.collection("users").document(user.uid)
                .set(userMap)
                .addOnSuccessListener { Log.d("Firestore", "User saved successfully") }
                .addOnFailureListener { e -> Log.w("Firestore", "Error saving user", e) }
        } else {
            Log.w("Firestore", "No logged-in user found")
        }
    }
}
