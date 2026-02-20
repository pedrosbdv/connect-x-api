package com.connectx.connectx_api.controller;

import com.connectx.connectx_api.dto.MessageResponseDTO;
import com.connectx.connectx_api.model.Message;
import com.connectx.connectx_api.response.ApiResponse;
import com.connectx.connectx_api.service.IMessageService;
import com.connectx.connectx_api.service.IUserService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Valid;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;


@RequiredArgsConstructor
@RestController

public class MessageController {

    private final IMessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;
    private final Validator validator;  // Bean do Hibernate Validator

    // Recebe mensagens do frontend via WebSocket
    @MessageMapping("/chat.send.{user}")
    public void addMessage(@DestinationVariable Long user, Message message) {

        // Validação manual equivalente ao @Valid
        Set<ConstraintViolation<Message>> violations = validator.validate(message);
        if (!violations.isEmpty()) {

            System.out.println("Erro de validação: " + violations);
            return; // não salva nem envia
        }



        // Salva a mensagem no banco
        Message savedMessage = messageService.addMessage(message);

        MessageResponseDTO dto = new MessageResponseDTO(
                savedMessage.getId(),
                savedMessage.getMessage(),
                savedMessage.getDateMessage(),
                savedMessage.getSender().getId(),
                savedMessage.getConversation().getId(),
                savedMessage.getRead()
        );

        // Envia para o tópico do usuário específico
        messagingTemplate.convertAndSend("/topics/chat." + user, dto);
    }



}
