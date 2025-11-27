package com.chitchat.domain.usecase

import com.chitchat.domain.repository.profile.ProfileScreenRepository


class SignOut(
    private val profileScreenRepository: ProfileScreenRepository
) {
    suspend operator fun invoke() = profileScreenRepository.signOut()
}