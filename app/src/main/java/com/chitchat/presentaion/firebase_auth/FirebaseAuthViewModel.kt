package com.chitchat.presentaion.firebase_auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chitchat.data.Response
import com.chitchat.domain.repository.FirebaseAuthRepo
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthCredential
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.database.core.view.View
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class FirebaseAuthViewModel @Inject constructor(
    private val repo: FirebaseAuthRepo
) : ViewModel() {

    private val _loginState = MutableStateFlow<Response<FirebaseUser>?>(null)
    val userState = _loginState.asStateFlow()

    private val _signUpState = MutableStateFlow<Response<FirebaseUser>?>(null)
    val signUpState = _signUpState.asStateFlow()

    val currentUser: FirebaseUser?
        get() = repo.currentUser

    init {
        if (currentUser != null) {
            _loginState.value = Response.Success(repo.currentUser!!)
        }
    }

    fun login(email: String, password: String) = viewModelScope.launch {
        _loginState.value = Response.Loading()
        val result = repo.loginUser(email, password)
        _loginState.value = result
    }

    fun signup(email: String, password: String, name: String) = viewModelScope.launch {
        _signUpState.value = Response.Loading()
        val result = repo.signUpUser(email, password, name)
        _signUpState.value = result
    }

    fun logout() = viewModelScope.launch {
        repo.logOutUser()
        _signUpState.value = null
        _loginState.value = null
    }

}