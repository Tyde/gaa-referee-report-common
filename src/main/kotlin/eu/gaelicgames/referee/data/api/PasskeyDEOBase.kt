package eu.gaelicgames.referee.data.api

import kotlinx.serialization.Serializable

@Serializable
data class PasskeyChallengeResponseDEO(
    val challengeId: String,
    val optionsJson: String
)

@Serializable
data class PasskeyRegistrationFinishDEO(
    val challengeId: String,
    val name: String,
    val credentialJson: String
)

@Serializable
data class PasskeyLoginStartDEO(
    val mail: String? = null
)

@Serializable
data class PasskeyLoginFinishDEO(
    val challengeId: String,
    val credentialJson: String
)

@Serializable
data class PasskeyLoginResponseDEO(
    val success: Boolean,
    val redirectUrl: String = "/"
)

@Serializable
data class PasskeyDEO(
    val id: Long,
    val name: String,
    val createdAt: String,
    val lastUsedAt: String?,
    val backupEligible: Boolean,
    val backupState: Boolean,
    val transports: List<String> = emptyList()
)

@Serializable
data class RenamePasskeyDEO(
    val id: Long,
    val name: String
)

@Serializable
data class DeletePasskeyDEO(
    val id: Long
)
