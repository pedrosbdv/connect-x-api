package com.connectx.connectx_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class MessageResponseDTO {

    private Long id;
    private String message;
    private LocalDateTime dateMessage;
    private Long senderId;
    private Long conversationId;
    private Boolean isRead;

}
