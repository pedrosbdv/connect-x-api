package com.connectx.connectx_api.service;

import com.connectx.connectx_api.exceptions.UserNotFoundException;
import com.connectx.connectx_api.model.Conversation;
import com.connectx.connectx_api.model.Message;
import com.connectx.connectx_api.model.User;
import com.connectx.connectx_api.repository.ConversationRepository;
import com.connectx.connectx_api.repository.MessageRepository;
import com.connectx.connectx_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MessageService implements IMessageService {

    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;

    public Message addMessage(Message message) {
        // 1. Pega o ID da conversa que veio no JSON
        Long convId = message.getConversation().getId();

        // 2. Busca a conversa no banco
        Conversation conversation = conversationRepository.findById(convId)
                .orElseThrow(() -> new RuntimeException("Conversa não encontrada com ID: " + convId));

        // 3. Associa a conversa encontrada à mensagem
        // Isso preenche automaticamente o conversation_id na tabela message
        message.setConversation(conversation);

        // 4. Salva a mensagem
        return messageRepository.save(message);
    }


}
