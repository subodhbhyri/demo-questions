package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ContactController {
    @Autowired
    private ContactService contactService;

    @GetMapping("/contacts")
    public ResponseEntity<List<Contact>> getAllContacts() {
        List<Contact> contacts = contactService.getAllContacts();
        return new ResponseEntity<>(contacts, HttpStatus.OK);
    }

    @GetMapping("/contacts/{id}")
    public ResponseEntity<Contact> getContact(@PathVariable int id) {
        Contact contact = contactService.getContactById(id);
        return new ResponseEntity<>(contact, HttpStatus.OK);
    }

    @PostMapping("/contacts")
    public ResponseEntity<Contact> addContact(@RequestBody Contact contact) {
        Contact cont = contactService.addContact(contact);
        return new ResponseEntity<>(cont, HttpStatus.CREATED);
    }

    @PutMapping("/contacts/{id}")
    public ResponseEntity<Contact> updateContact(@RequestBody Contact contact, @PathVariable int id) {
        Contact cont = contactService.updateContact(contact, id);
        return new ResponseEntity<>(cont, HttpStatus.OK);
    }

    @DeleteMapping("/contacts/{id}")
    public ResponseEntity<Contact> deleteContact(@PathVariable int id) {
        Contact contact = contactService.deleteContact(id);
        return new ResponseEntity<>(contact, HttpStatus.OK);
    }
}
