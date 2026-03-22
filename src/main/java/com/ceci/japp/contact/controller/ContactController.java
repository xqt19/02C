package com.ceci.japp.contact.controller;

import com.ceci.japp.contact.service.IContactService;
import com.ceci.japp.dto.ContactRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final IContactService contactService;

    @PostMapping(version="1.0")
    public ResponseEntity<String> saveContactMsg(@RequestBody ContactRequestDto contactRequestDto){
        boolean isSaved = contactService.saveContact(contactRequestDto);
        return isSaved ? ResponseEntity.status(HttpStatus.OK).body("Request processed successfully")
                : ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Request processing failed");
    }
    @PostMapping(version="2.0+")
    public ResponseEntity<String> saveContactMsg2(@RequestBody ContactRequestDto contactRequestDto){
        boolean isSaved = contactService.saveContact(contactRequestDto);
        return isSaved ? ResponseEntity.status(HttpStatus.OK).body("Request v2 successfully")
                : ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Request v2 failed");
    }
}
