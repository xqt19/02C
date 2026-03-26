package com.ceci.japp.contact.controller;

import com.ceci.japp.contact.service.IContactService;
import com.ceci.japp.dto.ContactRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final IContactService contactService;

    @PostMapping(version="1.0")
    public ResponseEntity<String> saveContactMsg(@RequestBody @Valid ContactRequestDto contactRequestDto){
        boolean isSaved = contactService.saveContact(contactRequestDto);
        return isSaved ? ResponseEntity.status(HttpStatus.OK).body("Request processed successfully")
                : ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Request processing failed");
    }
    @PostMapping(version="2.0+")
    public ResponseEntity<String> saveContactMsg2(@RequestBody @Valid ContactRequestDto contactRequestDto){
        boolean isSaved = contactService.saveContact(contactRequestDto);
        return isSaved ? ResponseEntity.status(HttpStatus.OK).body("Request v2 successfully")
                : ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Request v2 failed");
    }

    @GetMapping(version="1.0+")
    public ResponseEntity<String> fetchOpenContacts(@RequestParam
                    @Validated @NotBlank(message="Status cannot be blank")
                    @Size(min=4, message="Status string must be at least length of 4")
                    String status){
        return ResponseEntity.status(HttpStatus.OK).body("Here are the contacts with status of: " + status);
    }
}
