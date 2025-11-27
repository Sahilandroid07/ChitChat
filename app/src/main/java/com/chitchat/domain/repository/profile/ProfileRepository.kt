package com.chitchat.domain.repository.profile

import android.net.Uri
import com.chitchat.data.Response
import com.chitchat.domain.model.User
import com.chitchat.domain.model.UserStatus
import kotlinx.coroutines.flow.Flow


interface ProfileScreenRepository {
    suspend fun signOut(): Flow<Response<Boolean>>
    suspend fun uploadPictureToFirebase(url: Uri): Flow<Response<String>>
    suspend fun createOrUpdateProfileToFirebase(user: User): Flow<Response<Boolean>>
    suspend fun loadProfileFromFirebase(): Flow<Response<User>>
    suspend fun setUserStatusToFirebase(userStatus: UserStatus): Flow<Response<Boolean>>
}