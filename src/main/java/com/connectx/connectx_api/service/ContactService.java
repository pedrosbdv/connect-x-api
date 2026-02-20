package com.connectx.connectx_api.service;


import com.connectx.connectx_api.model.Contact;
import com.connectx.connectx_api.model.User;
import com.connectx.connectx_api.repository.ContactRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ContactService implements IContactService {

    private final ContactRepository contactRepository;

    public Contact addContact(Contact contact) {
        return contactRepository.save(contact);
    }
}
