package com.chitchat.domain.usecase

import com.chitchat.domain.model.UserStatus
import com.chitchat.domain.repository.profile.ProfileScreenRepository

class SetUserStatusToFirebase(
    private val profileScreenRepository: ProfileScreenRepository
) {
    suspend operator fun invoke(userStatus: UserStatus) =
        profileScreenRepository.setUserStatusToFirebase(userStatus)
}