package com.ceci.japp.contact.service;

import com.ceci.japp.dto.ContactRequestDto;

public interface IContactService {

    boolean saveContact(ContactRequestDto contactRequestDto);
}
