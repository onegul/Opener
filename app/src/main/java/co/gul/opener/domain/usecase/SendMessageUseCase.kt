package co.gul.opener.domain.usecase

import co.gul.opener.core.data.model.Message
import co.gul.opener.core.data.repository.DiscoveryRepository
import co.gul.opener.core.data.repository.MessageRepository
import co.gul.opener.core.data.repository.ProfileRepository
import java.util.UUID
import javax.inject.Inject

class SendMessageUseCase @Inject constructor(
    private val messageRepository: MessageRepository,
    private val discoveryRepository: DiscoveryRepository,
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(peerId: String, text: String, conversationId: String): Boolean {
        val profile = profileRepository.getProfile() ?: return false
        val message = Message(
            id = UUID.randomUUID().toString(),
            conversationId = conversationId,
            senderId = profile.id,
            text = text,
            timestamp = System.currentTimeMillis(),
            isOutgoing = true
        )
        messageRepository.insertMessage(message)
        return discoveryRepository.sendMessage(peerId, message)
    }
}