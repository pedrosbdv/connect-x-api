package com.connectx.connectx_api.service;

import com.connectx.connectx_api.dto.ConversationListDTO;
import com.connectx.connectx_api.repository.ConversationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationService implements IConversationService {

    private final ConversationRepository conversationRepository;

    public List<ConversationListDTO> listUserConversations(Long userId) {
        return conversationRepository.findConversationsWithUnreadMessages(userId);
    }
}
