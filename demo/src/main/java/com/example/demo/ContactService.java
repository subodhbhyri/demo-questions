package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    public Contact getContactById(int id) {
        return contactRepository.findById(id).orElse(null);
    }

    public Contact addContact(Contact contact) {
        return contactRepository.save(contact);
    }

    public Contact updateContact(Contact contact, int id) {
        Contact oldContact = contactRepository.findById(id).orElse(null);
        if (oldContact != null) {
            oldContact.setName(contact.getName());
            oldContact.setPhone(contact.getPhone());
            oldContact.setEmail(contact.getEmail());
            return contactRepository.save(oldContact);
        }
        return null;
    }

    public Contact deleteContact(int id) {
        Contact oldContact = contactRepository.findById(id).orElse(null);
        if(oldContact != null) {
            contactRepository.delete(oldContact);
        }
        return oldContact;
    }
}
