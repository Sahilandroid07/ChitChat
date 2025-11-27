package com.chitchat.domain.usecase

import com.chitchat.domain.model.User
import com.chitchat.domain.repository.profile.ProfileScreenRepository


class CreateOrUpdateProfileToFirebase(
    private val profileScreenRepository: ProfileScreenRepository
) {
    suspend operator fun invoke(user: User) =
        profileScreenRepository.createOrUpdateProfileToFirebase(user)
}