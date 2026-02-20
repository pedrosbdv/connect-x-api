package com.connectx.connectx_api.controller;

import com.connectx.connectx_api.dto.ConversationListDTO;
import com.connectx.connectx_api.service.ConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/conversation")
public class ConversationController {

    private final ConversationService conversationService;

    @GetMapping("/user/{userId}")
    public List<ConversationListDTO> list(@PathVariable Long userId) {
        return conversationService.listUserConversations(userId);
    }

}
