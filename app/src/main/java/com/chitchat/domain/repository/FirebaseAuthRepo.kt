package com.chitchat.domain.repository

import com.chitchat.data.Response
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

interface FirebaseAuthRepo {
    val currentUser: FirebaseUser?
    suspend fun loginUser(email: String, password: String): Response<FirebaseUser>
    suspend fun signUpUser(email: String, password: String, name: String): Response<FirebaseUser>
    fun logOutUser()
}