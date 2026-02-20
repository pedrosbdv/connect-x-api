package com.connectx.connectx_api.controller;

import com.connectx.connectx_api.model.Contact;
import com.connectx.connectx_api.model.User;
import com.connectx.connectx_api.response.ApiResponse;
import com.connectx.connectx_api.service.IContactService;
import com.connectx.connectx_api.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/contact")
public class ContactController {

    private final IContactService contactService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addContact(@Valid @RequestBody Contact contact) {
        Contact theContact = contactService.addContact(contact);
        return  ResponseEntity.ok(new ApiResponse("Success", theContact));
    }
}
