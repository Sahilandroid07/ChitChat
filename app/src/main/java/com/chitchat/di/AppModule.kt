package com.chitchat.di

import com.chitchat.domain.repository.FirebaseAuthRepo
import com.chitchat.data.repository.FirebaseAuthRepoImpl
import com.chitchat.data.repository.ProfileScreenRepositoryImpl
import com.chitchat.domain.repository.profile.ProfileScreenRepository
import com.chitchat.domain.usecase.CreateOrUpdateProfileToFirebase
import com.chitchat.domain.usecase.LoadProfileFromFirebase
import com.chitchat.domain.usecase.ProfileScreenUseCases
import com.chitchat.domain.usecase.SetUserStatusToFirebase
import com.chitchat.domain.usecase.SignOut
import com.chitchat.domain.usecase.UploadPictureToFirebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class AppModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun providesFirebaseStore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideFirebaseStorage(): FirebaseStorage = FirebaseStorage.getInstance()

    @Provides
    @Singleton
    fun providesFirebaseDatabase(): FirebaseDatabase = FirebaseDatabase.getInstance()

    @Provides
    @Singleton
    fun providesFirebaseAuthRepo(impl: FirebaseAuthRepoImpl): FirebaseAuthRepo = impl

    @Provides
    @Singleton
    fun providesProfileRepository(
        auth: FirebaseAuth,
        database: FirebaseDatabase,
        storage: FirebaseStorage
    ): ProfileScreenRepository = ProfileScreenRepositoryImpl(auth = auth, database = database, storage = storage)

    @Provides
    @Singleton
    fun provideProfileUseCase(profileRepo: ProfileScreenRepository) =
        ProfileScreenUseCases(
            createOrUpdateProfileToFirebase = CreateOrUpdateProfileToFirebase(profileRepo),
            loadProfileFromFirebase = LoadProfileFromFirebase(profileRepo),
            setUserStatusToFirebase = SetUserStatusToFirebase(profileRepo),
            signOut = SignOut(profileRepo),
            uploadPictureToFirebase = UploadPictureToFirebase(profileRepo)
        )
}