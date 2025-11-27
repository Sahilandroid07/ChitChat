package com.chitchat.data.repository

import com.chitchat.data.Response
import com.chitchat.domain.repository.FirebaseAuthRepo
import com.chitchat.util.firebase_utils.await
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import javax.inject.Inject

class FirebaseAuthRepoImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : FirebaseAuthRepo {
    override val currentUser: FirebaseUser?
        get() = firebaseAuth.currentUser

    override suspend fun loginUser(email: String, password: String): Response<FirebaseUser> {
        return try {
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            Response.Success(result.user!!)
        } catch (e: Exception) {
            Response.Error(message = e.message)
        }
    }

    override suspend fun signUpUser(email: String, password: String, name: String): Response<FirebaseUser> {
        return try {
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            result?.user?.updateProfile(UserProfileChangeRequest.Builder().setDisplayName(name).build())?.await()
            Response.Success(result.user!!)
        } catch (e: Exception) {
            Response.Error(message = e.message)
        }
    }

    override fun logOutUser() {
        firebaseAuth.signOut()
    }
}