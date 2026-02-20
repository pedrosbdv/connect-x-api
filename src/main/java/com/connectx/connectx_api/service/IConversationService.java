package com.connectx.connectx_api.service;

import com.connectx.connectx_api.dto.ConversationListDTO;
import com.connectx.connectx_api.model.Conversation;

import java.util.List;


public interface IConversationService {

    List<ConversationListDTO> listUserConversations(Long userId);
}
