package com.ceci.japp.contact.service.impl;

import com.ceci.japp.contact.service.IContactService;
import com.ceci.japp.dto.ContactRequestDto;
import com.ceci.japp.entity.Contact;
import com.ceci.japp.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements IContactService {

    private final ContactRepository contactRepository;

    @Override
    public boolean saveContact(ContactRequestDto contactRequestDto) {
        Contact contact = contactRepository.save(transformToEntity(contactRequestDto));
        return contact != null && contact.getId() != null;
    }

    private Contact transformToEntity(ContactRequestDto contactRequestDto){
        Contact contact =  new Contact();
        BeanUtils.copyProperties(contactRequestDto,contact);
        contact.setCreatedAt(Instant.now());
        contact.setCreatedBy("System");
        contact.setStatus("NEW");
        return contact;
    }
}
