package com.chitchat.data.repository

import android.net.Uri
import com.chitchat.data.Response
import com.chitchat.domain.model.User
import com.chitchat.domain.model.UserStatus
import com.chitchat.domain.repository.profile.ProfileScreenRepository
import com.chitchat.util.firebase_utils.await
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.storage.FirebaseStorage
import com.onesignal.OneSignal
import kotlinx.coroutines.NonCancellable.cancel
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import java.util.UUID
import javax.inject.Inject

class ProfileScreenRepositoryImpl @Inject constructor(
    private val auth: FirebaseAuth,
    private val database: FirebaseDatabase,
    private val storage: FirebaseStorage,
)  : ProfileScreenRepository {
    override suspend fun signOut(): Flow<Response<Boolean>> = flow {
        try {
            emit(Response.Loading())
            emit(Response.Success(true))
        } catch (e: Exception) {
            emit(Response.Error(data = null, e.message))
        }
    }

    override suspend fun uploadPictureToFirebase(url: Uri): Flow<Response<String>> = flow {
        try {
            emit(Response.Loading())
            val uuidImage = UUID.randomUUID()
            val imageName = "images/$uuidImage.jpg"
            val storageRef = storage.reference.child(imageName)
            storageRef.putFile(url).apply {}.await()
            val downloadUrl = storageRef.downloadUrl.await().toString()

            emit(Response.Success(downloadUrl))
        } catch (e: Exception) {
            emit(Response.Error(message = e.message))
        }
    }

    override suspend fun createOrUpdateProfileToFirebase(user: User): Flow<Response<Boolean>> = flow {
        try {
            emit(Response.Loading())
            val userUUId = auth.currentUser?.uid ?: ""
            val userEmail = auth.currentUser?.email ?: ""
            val oneSignalId = OneSignal.User.pushSubscription.id
            val databaseReference =  database.getReference("Profiles/$userUUId/profile")
            val profileMapOf = mapOf(
                "profileUUID" to userUUId,
                "userEmail" to userEmail,
                "oneSignalId" to oneSignalId,
                "userName" to user.userName,
                "userSurName" to user.userSurName,
                "userBio" to user.userBio,
                "userProfilePictureUrl" to user.userProfilePictureUrl,
                "userPhoneNumber" to user.userPhoneNumber,
                "status" to UserStatus.ONLINE.toString()
            ).filterValues { it.isNotBlank() }
            databaseReference.updateChildren(profileMapOf).await()
            emit(Response.Success(true))
        } catch (e: Exception) {
            emit(Response.Error(message = e.message))
        }
    }

    override suspend fun loadProfileFromFirebase(): Flow<Response<User>> = callbackFlow {
        try {
            val userUUID = auth.currentUser?.uid ?: ""
            trySend(Response.Loading())
            val databaseRef = database.getReference("Profile/$userUUID/profile")
            val listener = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val user = snapshot.getValue(User::class.java)
                    trySend(Response.Success(user ?: User()))
                }

                override fun onCancelled(error: DatabaseError) {
                    trySend(Response.Error(message = error.message))
                }
            }
            databaseRef.addValueEventListener(listener)
            awaitCancellation()
        } catch (e: Exception) {
            trySend(Response.Error(message = e.message))
        }
    }

    override suspend fun setUserStatusToFirebase(userStatus: UserStatus): Flow<Response<Boolean>> = flow {
        val user = auth.currentUser
        if (user == null) {
            emit(Response.Error(message = "User not logged in!"))
            return@flow
        }
        try {
            val userUUID = user.uid
            val databaseRef = database.getReference("Profile/$userUUID/profile/status")
            databaseRef.setValue(userStatus.toString()).await()
            emit(Response.Success(true))
        } catch (e: Exception) {
            emit(Response.Error(message = e.message))
        }
    }
}