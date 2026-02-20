package com.connectx.connectx_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public interface ConversationListDTO {

    Long getId();
    Long getContactId();
    String getContactName();
    Long getUnreadMessages();
    String getLastMessage();
    LocalDateTime getLastMessageDate();
}
